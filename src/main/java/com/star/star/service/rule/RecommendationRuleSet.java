package com.star.star.service.rule;

import com.star.star.model.ProductRecommendation;

import java.util.Optional;
import java.util.UUID;

public interface RecommendationRuleSet {
    Optional<ProductRecommendation> evaluate(UUID userId) ;
}
