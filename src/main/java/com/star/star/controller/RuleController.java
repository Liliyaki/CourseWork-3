package com.star.star.controller;

import com.star.star.dto.DynamicRuleRequest;
import com.star.star.dto.DynamicRuleResponse;
import com.star.star.dto.RuleListResponse;
import com.star.star.service.DynamicRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/rule")
public class RuleController {

    @Autowired
    private DynamicRuleService ruleService;

    @PostMapping
    public ResponseEntity<DynamicRuleResponse> createRule(@RequestBody DynamicRuleRequest request) {
        DynamicRuleResponse response = ruleService.createRule(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<RuleListResponse> getAllRules() {
        List<DynamicRuleResponse> rules = ruleService.getAllRules();
        return ResponseEntity.ok(new RuleListResponse(rules));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteRule(@PathVariable UUID productId) {
        ruleService.deleteRule(productId);
        return ResponseEntity.noContent().build();
    }
}
