package vn.rikkei.libra.ai;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Yêu cầu gợi ý sách bằng ngôn ngữ tự nhiên. */
public record RecommendationRequest(
        @NotBlank(message = "query không được để trống")
        @Size(max = 500, message = "query tối đa 500 ký tự")
        String query,

        @Min(value = 1, message = "limit phải từ 1 đến 5")
        @Max(value = 5, message = "limit phải từ 1 đến 5")
        Integer limit) {
}
