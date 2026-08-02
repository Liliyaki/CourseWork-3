package com.star.star.repository;

import com.star.star.enums.ComparisonOperator;
import com.star.star.enums.ProductType;
import com.star.star.enums.TransactionType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public class RecommendationRepository {

    private final JdbcTemplate jdbcTemplate;

    public RecommendationRepository(@Qualifier("primaryJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Cacheable(value = "userOfCache", key = "#userId.toString() + '_' + #productType")
    public boolean isUserOfProduct(UUID userId, ProductType productType) {
        String sql = """
                SELECT COUNT(*) > 0
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                """;
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, userId, productType.name()));
    }


    @Cacheable(value = "activeUserOfCache", key = "#userId.toString() + '_' + #productType")
    public boolean isActiveUserOfProduct(UUID userId, ProductType productType) {
        String sql = """
                SELECT COUNT(*) >= 5
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                """;
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, userId, productType.name()));
    }


    @Cacheable(value = "transactionSumCache", key = "#userId.toString() + '_' + #productType + '_' + #transactionType")
    public BigDecimal getTransactionSum(UUID userId, ProductType productType, TransactionType transactionType) {
        String sql = """
                SELECT  COALESCE(SUM(t.amount), 0)
                FROM transaction t
                JOIN product p ON t.product_id = p.id
                WHERE t.user_id = ?
                AND p.type = ?
                AND t.type = ?
                """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class,
                userId, productType.name(), transactionType.name());
    }


    public boolean compareTransactionSum(UUID userId, ProductType productType,
                                         TransactionType transactionType,
                                         ComparisonOperator operator,
                                         BigDecimal compareValue) {
        BigDecimal sum = getTransactionSum(userId, productType, transactionType);
        return compareBigDecimals(sum, operator, compareValue);
    }


    @Cacheable(value = "transactionSumCompareCache", key = "#userId.toString() + '_' + #productType + '_' + #transactionType + '_' + #operator + '_' + #compareValue")
    public boolean compareTransactionSumWithCache(UUID userId, ProductType productType,
                                                  TransactionType transactionType,
                                                  ComparisonOperator operator,
                                                  BigDecimal compareValue) {
        return compareTransactionSum(userId, productType, transactionType, operator, compareValue);
    }


    public boolean compareDepositWithWithdraw(UUID userId, ProductType productType, ComparisonOperator operator) {
        BigDecimal depositSum = getTransactionSum(userId, productType, TransactionType.DEPOSIT);
        BigDecimal withdrawSum = getTransactionSum(userId, productType, TransactionType.WITHDRAW);
        return compareBigDecimals(depositSum, operator, withdrawSum);
    }


    private boolean compareBigDecimals(BigDecimal value1, ComparisonOperator operator, BigDecimal value2) {
        int comparison = value1.compareTo(value2);
        return switch (operator) {
            case GT -> comparison > 0;
            case LT -> comparison < 0;
            case EQ -> comparison == 0;
            case GE -> comparison >= 0;
            case LE -> comparison <= 0;
        };
    }


    @Deprecated
    public boolean usesAnyProductWithType(UUID userId, String productType) {
        return isUserOfProduct(userId, ProductType.valueOf(productType));
    }

    @Deprecated
    public boolean doesNotUseProductType(UUID userId, String productType) {
        return !isUserOfProduct(userId, ProductType.valueOf(productType));
    }

    @Deprecated
    public BigDecimal getDepositSumByProductType(UUID userId, String productType) {
        return getTransactionSum(userId, ProductType.valueOf(productType), TransactionType.DEPOSIT);
    }

    @Deprecated
    public BigDecimal getWithdrawSumByProductType(UUID userId, String productType) {
        return getTransactionSum(userId, ProductType.valueOf(productType), TransactionType.WITHDRAW);
    }
}
