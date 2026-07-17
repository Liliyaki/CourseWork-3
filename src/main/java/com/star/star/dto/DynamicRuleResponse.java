package com.star.star.dto;

import java.util.List;
import java.util.UUID;

public class DynamicRuleResponse {
    private UUID id;
    private String productName;
    private UUID productId;
    private String productText;
    private List<RuleQueryDto> rule;


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public String getProductText() {
        return productText;
    }

    public void setProductText(String productText) {
        this.productText = productText;
    }

    public List<RuleQueryDto> getRule() {
        return rule;
    }

    public void setRule(List<RuleQueryDto> rule) {
        this.rule = rule;
    }

    public static class RuleQueryDto {
        private String query;
        private List<String> arguments;
        private Boolean negate;

        public String getQuery() {
            return query;
        }

        public void setQuery(String query) {
            this.query = query;
        }

        public List<String> getArguments() {
            return arguments;
        }

        public void setArguments(List<String> arguments) {
            this.arguments = arguments;
        }

        public Boolean getNegate() {
            return negate;
        }

        public void setNegate(Boolean negate) {
            this.negate = negate;
        }
    }
}
