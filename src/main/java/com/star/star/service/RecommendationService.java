package com.star.star.service;

import com.star.star.dto.RecommendationResponse;
import com.star.star.model.ProductRecommendation;
import com.star.star.service.rule.RecommendationRuleSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    @Autowired
    private List<RecommendationRuleSet> ruleSets;

    public RecommendationResponse getRecommendations(UUID userId) {
        List<RecommendationResponse.RecommendationItem> recommendations = ruleSets.stream()
                .map(rule -> rule.evaluate(userId))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(this::convertToDto)
                .collect(Collectors.toList());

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