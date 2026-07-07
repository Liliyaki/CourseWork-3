package com.star.star.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public class RecommendationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    public boolean hasProductType(UUID userId, String productType) {
        String sql = """
                SELECT COUNT(*) > 0
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                """;
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, userId, productType));
    }


    public BigDecimal getDepositSumByProductType(UUID userId, String productType) {
        String sql = """
                SELECT COALESCE(SUM(t.amount), 0)
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                AND t.type = 'DEPOSIT'
                """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class, userId, productType);
    }


    public BigDecimal getWithdrawSumByProductType(UUID userId, String productType) {
        String sql = """
                SELECT COALESCE(SUM(t.amount), 0)
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                AND t.type = 'WITHDRAW'
                """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class, userId, productType);
    }


    public boolean usesAnyProductWithType(UUID userId, String productType) {
        return hasProductType(userId, productType);
    }


    public boolean doesNotUseProductType(UUID userId, String productType) {
        return !hasProductType(userId, productType);
    }
}
