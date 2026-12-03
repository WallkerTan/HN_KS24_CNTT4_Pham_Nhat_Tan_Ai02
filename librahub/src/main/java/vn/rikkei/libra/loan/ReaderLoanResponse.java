package vn.rikkei.libra.loan;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** DTO trả về cho API lịch sử/trạng thái mượn sách của bạn đọc. */
public record ReaderLoanResponse(
        Long id,
        Long bookId,
        String bookTitle,
        LocalDate borrowedAt,
        LocalDate dueDate,
        LocalDate returnedAt,
        Integer renewCount,
        String status,
        long overdueDays,
        long lateFee) {

    public static final long LATE_FEE_PER_DAY = 5_000L;

    /** Gọi trong transaction vì book được nạp LAZY. */
    public static ReaderLoanResponse from(Loan loan, LocalDate today) {
        String status = resolveStatus(loan, today);
        long overdueDays = resolveOverdueDays(loan, status, today);
        long lateFee = overdueDays * LATE_FEE_PER_DAY;
        return new ReaderLoanResponse(
                loan.getId(),
                loan.getBook().getId(),
                loan.getBook().getTitle(),
                loan.getBorrowedAt(),
                loan.getDueDate(),
                loan.getReturnedAt(),
                loan.getRenewCount(),
                status,
                overdueDays,
                lateFee);
    }

    public static String resolveStatus(Loan loan, LocalDate today) {
        if (loan.getReturnedAt() != null) {
            return "RETURNED";
        }
        if (loan.getDueDate().isBefore(today)) {
            return "OVERDUE";
        }
        return "ACTIVE";
    }

    private static long resolveOverdueDays(Loan loan, String status, LocalDate today) {
        return switch (status) {
            case "OVERDUE" -> ChronoUnit.DAYS.between(loan.getDueDate(), today);
            case "RETURNED" -> loan.getReturnedAt().isAfter(loan.getDueDate())
                    ? ChronoUnit.DAYS.between(loan.getDueDate(), loan.getReturnedAt())
                    : 0L;
            default -> 0L;
        };
    }
}
