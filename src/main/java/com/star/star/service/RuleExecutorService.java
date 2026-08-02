package com.star.star.service;

import com.star.star.entity.DynamicRule;
import com.star.star.entity.RuleQuery;
import com.star.star.enums.ComparisonOperator;
import com.star.star.enums.ProductType;
import com.star.star.enums.QueryType;
import com.star.star.enums.TransactionType;
import com.star.star.model.ProductRecommendation;
import com.star.star.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class RuleExecutorService {

    @Autowired
    private RecommendationRepository repository;

    public boolean executeRule(DynamicRule rule, UUID userId) {
        return rule.getRuleQueries().stream()
                .allMatch(query -> executeQuery(query, userId));
    }

    private boolean executeQuery(RuleQuery query, UUID userId) {
        boolean result = switch (query.getQueryType()) {
            case USER_OF -> executeUserOfQuery(query, userId);
            case ACTIVE_USER_OF -> executeActiveUserOfQuery(query, userId);
            case TRANSACTION_SUM_COMPARE -> executeTransactionSumCompare(query, userId);
            case TRANSACTION_SUM_COMPARE_DEPOSIT_WITHDRAW ->
                    executeTransactionSumCompareDepositWithdraw(query, userId);
        };


        return query.getNegate() ? !result : result;
    }

    private boolean executeUserOfQuery( RuleQuery query, UUID userId) {
        String productTypeStr = query.getArguments().get(0);
        ProductType productType = ProductType.valueOf(productTypeStr);
        return repository.isUserOfProduct(userId, productType);
    }

    private boolean executeActiveUserOfQuery(RuleQuery query, UUID userId) {
        String productTypeStr = query.getArguments().get(0);
        ProductType productType = ProductType.valueOf(productTypeStr);
        return repository.isActiveUserOfProduct(userId, productType);
    }

    private boolean executeTransactionSumCompare(RuleQuery query, UUID userId) {
        List<String> args = query.getArguments();
        ProductType productType = ProductType.valueOf(args.get(0));
        TransactionType transactionType = TransactionType.valueOf(args.get(1));
        ComparisonOperator operator = ComparisonOperator.fromSymbol(args.get(2));
        BigDecimal compareValue = new BigDecimal(args.get(3));

        return repository.compareTransactionSumWithCache(
                userId, productType, transactionType, operator, compareValue
        );
    }

    private boolean executeTransactionSumCompareDepositWithdraw(RuleQuery query, UUID userId) {
        List<String> args = query.getArguments();
        ProductType productType = ProductType.valueOf(args.get(0));
        ComparisonOperator operator = ComparisonOperator.fromSymbol(args.get(1));

        return repository.compareDepositWithWithdraw(userId, productType, operator);
    }
}
