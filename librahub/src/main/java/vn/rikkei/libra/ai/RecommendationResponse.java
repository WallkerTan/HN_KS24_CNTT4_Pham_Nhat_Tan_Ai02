package vn.rikkei.libra.ai;

import java.util.List;

/** Kết quả API POST /api/ai/recommendations. */
public record RecommendationResponse(String query, List<RecommendationItem> items, String model) {
}
