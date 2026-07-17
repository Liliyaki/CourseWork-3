package com.star.star.service.rule;

import com.star.star.enums.ProductType;
import com.star.star.enums.TransactionType;
import com.star.star.model.ProductRecommendation;
import com.star.star.repository.RecommendationRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Component
public class Invest500Rule implements RecommendationRuleSet {

    private static final UUID PRODUCT_ID = UUID.fromString("147f6a0f-3b91-413b-ab99-87f081d60d5a");
    private static final String PRODUCT_NAME = "Invest 500";
    private static final String PRODUCT_TEXT = "Откройте свой путь к успеху с индивидуальным инвестиционным счетом (ИИС) от нашего банка! Воспользуйтесь налоговыми льготами и начните инвестировать с умом. Пополните счет до конца года и получите выгоду в виде вычета на взнос в следующем налоговом периоде. Не упустите возможность разнообразить свой портфель, снизить риски и следить за актуальными рыночными тенденциями. Откройте ИИС сегодня и станьте ближе к финансовой независимости!";

    private final RecommendationRepository repository;

    public Invest500Rule(RecommendationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ProductRecommendation> evaluate(UUID userId) {

        boolean hasDebit = repository.isUserOfProduct(userId, ProductType.DEBIT);
        if (!hasDebit) {
            return Optional.empty();
        }


        boolean hasInvest = repository.isUserOfProduct(userId, ProductType.INVEST);
        if (hasInvest) {
            return Optional.empty();
        }


        BigDecimal savingDeposits = repository.getTransactionSum(userId, ProductType.SAVING, TransactionType.DEPOSIT);
        if (savingDeposits.compareTo(new BigDecimal("1000")) <= 0) {
            return Optional.empty();
        }


        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}
