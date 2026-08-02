package com.star.star.service;

import com.star.star.dto.DynamicRuleRequest;
import com.star.star.dto.DynamicRuleResponse;
import com.star.star.entity.DynamicRule;
import com.star.star.entity.RuleQuery;
import com.star.star.enums.QueryType;
import com.star.star.repository.DynamicRuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DynamicRuleService  {

    @Autowired
    private DynamicRuleRepository ruleRepository;

    @Transactional
    public DynamicRuleResponse createRule(DynamicRuleRequest request) {
        DynamicRule rule = new DynamicRule();
        rule.setProductName(request.getProductName());
        rule.setProductId(request.getProductId());
        rule.setProductText(request.getProductText());

        List<RuleQuery> queries = request.getRule().stream()
                .map(dto -> {
                    RuleQuery query = new RuleQuery();
                    query.setQueryType(QueryType.valueOf(dto.getQuery()));
                    query.setArguments(dto.getArguments());
                    query.setNegate(dto.getNegate());
                    return query;
                })
                .collect(Collectors.toList());

        rule.setRuleQueries(queries);
        DynamicRule savedRule = ruleRepository.save(rule);
        return convertToResponse(savedRule);
    }

    public List<DynamicRuleResponse> getAllRules() {
        return ruleRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteRule(UUID productId) {
        // Находим правило по product_id
        DynamicRule rule = ruleRepository.findAll().stream()
                .filter(r -> r.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Rule not found for product: " + productId));
        ruleRepository.delete(rule);
    }

    public List<DynamicRule> getAllDynamicRules() {
        return ruleRepository.findAll();
    }

    private DynamicRuleResponse convertToResponse(DynamicRule rule) {
        DynamicRuleResponse response = new DynamicRuleResponse();
        response.setId(rule.getId());
        response.setProductName(rule.getProductName());
        response.setProductId(rule.getProductId());
        response.setProductText(rule.getProductText());

        List<DynamicRuleResponse.RuleQueryDto> queries = rule.getRuleQueries().stream()
                .map(q -> {
                    DynamicRuleResponse.RuleQueryDto dto = new DynamicRuleResponse.RuleQueryDto();
                    dto.setQuery(q.getQueryType().name());
                    dto.setArguments(q.getArguments());
                    dto.setNegate(q.getNegate());
                    return dto;
                })
                .collect(Collectors.toList());

        response.setRule(queries);
        return response;
    }
}