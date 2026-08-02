package com.star.star.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "dynamic_rules")
public class DynamicRule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Column(name = "product_text", columnDefinition = "TEXT 1")
    private String productText;

    @OneToMany(mappedBy = "dynamicRule", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<RuleQuery> ruleQueries;


    public DynamicRule() {}

    public DynamicRule(String productName, UUID productId, String productText, List<RuleQuery> ruleQueries) {
        this.productName = productName;
        this.productId = productId;
        this.productText = productText;
        this.ruleQueries = ruleQueries;
    }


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

    public List<RuleQuery> getRuleQueries() {
        return ruleQueries;
    }

    public void setRuleQueries(List<RuleQuery> ruleQueries) {
        this.ruleQueries = ruleQueries;
    }
}
