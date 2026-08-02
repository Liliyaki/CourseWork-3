package com.star.star.controller;

import com.star.star.dto.RecommendationResponse;
import com.star.star.service.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Контроллер для получения рекомендаций пользователям.
 * Предоставляет REST API для получения персонализированных рекомендаций
 * на основе статических и динамических правил.
 */
@RestController
@RequestMapping("/recommendation")
@Tag(name = "Recommendations", description = "API для получения рекомендаций пользователям")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    /**
     * Получение списка рекомендаций для пользователя.
     *
     * @param userId идентификатор пользователя в формате UUID
     * @return список рекомендаций или пустой массив, если рекомендаций нет
     */
    @GetMapping("/{userId}")
    @Operation(summary = "Получить рекомендации для пользователя1")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешное получение рекомендаций"),
            @ApiResponse(responseCode = "400", description = "Неверный формат userId"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    public ResponseEntity<RecommendationResponse> getRecommendations(
            @Parameter(description = "Идентификатор пользователя")
            @PathVariable String userId) {
        UUID userUuid = UUID.fromString(userId);
        RecommendationResponse response = recommendationService.getRecommendations(userUuid);
        return ResponseEntity.ok(response);
    }
}
