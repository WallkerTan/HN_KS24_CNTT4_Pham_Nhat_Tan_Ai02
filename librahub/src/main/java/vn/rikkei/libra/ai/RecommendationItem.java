package vn.rikkei.libra.ai;

/** Một cuốn sách được AI gợi ý (title, author lấy từ CSDL). */
public record RecommendationItem(Long bookId, String title, String author, String reason) {
}
