package com.star.star.service;

import com.star.star.dto.RecommendationResponse;
import com.star.star.model.ProductRecommendation;
import com.star.star.service.rule.RecommendationRuleSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RecommendationServiceTest {

    @Mock
    private RecommendationRuleSet rule1;

    @Mock
    private RecommendationRuleSet rule2;

    @Mock
    private RecommendationRuleSet rule3;

    @InjectMocks
    private RecommendationService service;

    private UUID userId;
    private ProductRecommendation product1;
    private ProductRecommendation product2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userId = UUID.randomUUID();
        product1 = new ProductRecommendation(
                UUID.randomUUID(),
                "Product 1",
                "Description 1"
        );
        product2 = new ProductRecommendation(
                UUID.randomUUID(),
                "Product 2",
                "Description 2"
        );


        service = new RecommendationService();
    }

    @Test
    void testGetRecommendations_WithRecommendations() {
        when(rule1.evaluate(userId)).thenReturn(Optional.of(product1));
        when(rule2.evaluate(userId)).thenReturn(Optional.empty());
        when(rule3.evaluate(userId)).thenReturn(Optional.of(product2));

        RecommendationResponse response = service.getRecommendations(userId);

        assertNotNull(response);
        assertEquals(userId, response.getUserId());
        assertEquals(2, response.getRecommendations().size());

        RecommendationResponse.RecommendationItem item1 = response.getRecommendations().get(0);
        assertEquals(product1.getProductName(), item1.getName());
        assertEquals(product1.getProductId().toString(), item1.getId());
        assertEquals(product1.getProductText(), item1.getText());
    }

    @Test
    void testGetRecommendations_NoRecommendations() {
        when(rule1.evaluate(userId)).thenReturn(Optional.empty());
        when(rule2.evaluate(userId)).thenReturn(Optional.empty());
        when(rule3.evaluate(userId)).thenReturn(Optional.empty());

        RecommendationResponse response = service.getRecommendations(userId);

        assertNotNull(response);
        assertEquals(userId, response.getUserId());
        assertTrue(response.getRecommendations().isEmpty());
    }
}