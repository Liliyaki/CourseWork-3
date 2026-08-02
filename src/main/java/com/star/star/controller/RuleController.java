package com.star.star.controller;

import com.star.star.dto.DynamicRuleRequest;
import com.star.star.dto.DynamicRuleResponse;
import com.star.star.dto.RuleListResponse;
import com.star.star.service.DynamicRuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Контроллер для управления динамическими правилами рекомендаций.
 * Предоставляет CRUD операции для динамических правил.
 */
@RestController
@RequestMapping("/rule")
@Tag(name = "Dynamic Rules", description = "API для управления динамическими правилами рекомендаций")
public class RuleController {

    @Autowired
    private DynamicRuleService ruleService;

    /**
     * Создание нового динамического правила.
     *
     * @param request DTO с данными правила
     * @return созданное правило с присвоенным ID
     */
    @PostMapping
    @Operation(summary = "Создать новое динамическое правило 1")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Правило успешно создано"),
            @ApiResponse(responseCode = "400", description = "Неверные данные запроса")
    })
    public ResponseEntity<DynamicRuleResponse> createRule(@RequestBody DynamicRuleRequest request) {
        DynamicRuleResponse response = ruleService.createRule(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    /**
     * Получение списка всех динамических правил.
     *
     * @return список всех правил
     */
    @GetMapping
    @Operation(summary = "Получить все динамические правила")
    @ApiResponse(responseCode = "200", description = "Список правил успешно получен")
    public ResponseEntity<RuleListResponse> getAllRules() {
        List<DynamicRuleResponse> rules = ruleService.getAllRules();
        return ResponseEntity.ok(new RuleListResponse(rules));
    }

    /**
     * Удаление динамического правила по ID продукта.
     *
     * @param productId идентификатор продукта
     * @return 204 No Content при успешном удалении
     */
    @DeleteMapping("/{productId}")
    @Operation(summary = "Удалить динамическое правило по ID продукта")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Правило успешно удалено"),
            @ApiResponse(responseCode = "404", description = "Правило не найдено")
    })
    public ResponseEntity<Void> deleteRule(@PathVariable UUID productId) {
        ruleService.deleteRule(productId);
        return ResponseEntity.noContent().build();
    }
}
