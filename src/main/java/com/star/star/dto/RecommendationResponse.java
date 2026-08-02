package com.star.star.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.UUID;

/**
 * DTO для ответа с рекомендациями.
 * Формат ответа соответствует требованиям ТЗ.
 */
@Schema(description = "Ответ с рекомендациями для пользователя")
public class RecommendationResponse {

    @Schema(description = "Идентификатор пользователя", example = "cd515076-5d8a-44be-930e-8d4fcb79f42d")
    @JsonProperty("user_id")
    private UUID userId;

    @Schema(description = "Список рекомендаций")
    private List<RecommendationItem> recommendations;

    public RecommendationResponse() {
    }

    public RecommendationResponse(UUID userId, List<RecommendationItem> recommendations) {
        this.userId = userId;
        this.recommendations = recommendations;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public List<RecommendationItem> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<RecommendationItem> recommendations) {
        this.recommendations = recommendations;
    }

    @Schema(description = "Элемент рекомендации")
    public static class RecommendationItem {

        @Schema(description = "Название продукта", example = "Invest 500")
        @JsonProperty("name")
        private String name;

        @Schema(description = "Идентификатор продукта", example = "147f6a0f-3b91-413b-ab99-87f081d60d5a")
        @JsonProperty("id")
        private String id;

        @Schema(description = "Текстовое описание продукта1")
        @JsonProperty("text")
        private String text;

        public RecommendationItem() {
        }

        public RecommendationItem(String name, String id, String text) {
            this.name = name;
            this.id = id;
            this.text = text;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}