package com.star.star.dto;

import java.util.List;

public class RuleListResponse {
    private List<DynamicRuleResponse> data;

    public RuleListResponse(List<DynamicRuleResponse> data) {
        this.data = data;
    }

    public List<DynamicRuleResponse> getData() {
        return data;
    }

    public void setData(List<DynamicRuleResponse> data) {
        this.data = data;
    }
}
