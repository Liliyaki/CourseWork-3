package com.star.star.service;

import com.star.star.dto.RecommendationResponse;
import com.star.star.entity.DynamicRule;
import com.star.star.model.ProductRecommendation;
import com.star.star.service.rule.RecommendationRuleSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    @Autowired
    private List<RecommendationRuleSet> fixedRuleSets;

    @Autowired
    private DynamicRuleService dynamicRuleService;

    @Autowired
    private RuleExecutorService ruleExecutorService;

    public RecommendationResponse getRecommendations(UUID userId) {
        List<RecommendationResponse.RecommendationItem> recommendations = new ArrayList<>();


        fixedRuleSets.stream()
                .map(rule -> rule.evaluate(userId))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(this::convertToDto)
                .forEach(recommendations::add);


        List<DynamicRule> dynamicRules = dynamicRuleService.getAllDynamicRules();
        for (DynamicRule rule : dynamicRules) {
            if (ruleExecutorService.executeRule(rule, userId)) {
                ProductRecommendation product = new ProductRecommendation(
                        rule.getProductId(),
                        rule.getProductName(),
                        rule.getProductText()
                );
                recommendations.add(convertToDto(product));
            }
        }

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