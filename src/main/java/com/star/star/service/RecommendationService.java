package com.star.star.service;

import com.star.star.dto.RecommendationResponse;
import com.star.star.entity.DynamicRule;
import com.star.star.model.ProductRecommendation;
import com.star.star.service.rule.RecommendationRuleSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Сервис для получения рекомендаций.
 * Объединяет статические и динамические правила для формирования
 * персонализированных рекомендаций пользователю.
 */
@Service
public class RecommendationService {

    private static final Logger logger = LoggerFactory.getLogger(RecommendationService.class);

    @Autowired
    private List<RecommendationRuleSet> fixedRuleSets;

    @Autowired
    private DynamicRuleService dynamicRuleService;

    @Autowired
    private RuleExecutorService ruleExecutorService;

    /**
     * Получение списка рекомендаций для пользователя.
     *
     * @param userId идентификатор пользователя
     * @return объект с рекомендациями
     */
    public RecommendationResponse getRecommendations(UUID userId) {
        logger.debug("Getting recommendations for user1: {}", userId);
        List<RecommendationResponse.RecommendationItem> recommendations = new ArrayList<>();

        // 1. Проверяем статические (фиксированные) правила
        fixedRuleSets.stream()
                .map(rule -> rule.evaluate(userId))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(this::convertToDto)
                .forEach(recommendations::add);

        // 2. Проверяем динамические правила
        List<DynamicRule> dynamicRules = dynamicRuleService.getAllDynamicRules();
        for (DynamicRule rule : dynamicRules) {
            if (ruleExecutorService.executeRule(rule, userId)) {
                ProductRecommendation product = new ProductRecommendation(
                        rule.getProductId(),
                        rule.getProductName(),
                        rule.getProductText()
                );
                recommendations.add(convertToDto(product));
                logger.debug("Dynamic rule matched for user: {}, product: {}", userId, rule.getProductName());
            }
        }

        logger.info("Found {} recommendations for user: {}", recommendations.size(), userId);
        return new RecommendationResponse(userId, recommendations);
    }

    private RecommendationResponse.RecommendationItem convertToDto(ProductRecommendation product) {
        return new RecommendationResponse.RecommendationItem(
                product.getProductName(),
                product.getProductId().toString(),
                product.getProductText()
        );
    }
}