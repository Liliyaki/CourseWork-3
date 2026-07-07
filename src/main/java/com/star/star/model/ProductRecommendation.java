package com.star.star.model;

import java.util.UUID;

public class ProductRecommendation {
    private UUID productId;
    private String productName;
    private String productText;

    public ProductRecommendation() {
    }

    public ProductRecommendation(UUID productId, String productName, String productText) {
        this.productId = productId;
        this.productName = productName;
        this.productText = productText;
    }

    // Геттеры и сеттеры
    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductText() {
        return productText;
    }

    public void setProductText(String productText) {
        this.productText = productText;
    }
}
