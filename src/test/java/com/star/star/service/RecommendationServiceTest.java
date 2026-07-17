package com.star.star.service;

import com.star.star.dto.DynamicRuleRequest;
import com.star.star.dto.DynamicRuleResponse;
import com.star.star.entity.DynamicRule;
import com.star.star.repository.DynamicRuleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DynamicRuleServiceTest {

    @Mock
    private DynamicRuleRepository ruleRepository;

    @InjectMocks
    private DynamicRuleService ruleService;

    @Test
    void testCreateRule() {

        DynamicRuleRequest request = new DynamicRuleRequest();
        request.setProductName("Test Product");
        request.setProductId(UUID.randomUUID());
        request.setProductText("Test Description");

        DynamicRuleRequest.RuleQueryDto query = new DynamicRuleRequest.RuleQueryDto();
        query.setQuery("USER_OF");
        query.setArguments(List.of("DEBIT"));
        query.setNegate(false);
        request.setRule(List.of(query));


        when(ruleRepository.save(any(DynamicRule.class))).thenAnswer(invocation -> {
            DynamicRule rule = invocation.getArgument(0);
            rule.setId(UUID.randomUUID());
            return rule;
        });


        DynamicRuleResponse response = ruleService.createRule(request);


        assertNotNull(response);
        assertNotNull(response.getId());
        assertEquals(request.getProductName(), response.getProductName());
        assertEquals(request.getProductId(), response.getProductId());
        assertEquals(1, response.getRule().size());

        verify(ruleRepository).save(any(DynamicRule.class));
    }
}