package com.star.star.service.rule;

import com.star.star.enums.ProductType;
import com.star.star.enums.TransactionType;
import com.star.star.model.ProductRecommendation;
import com.star.star.repository.RecommendationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

/**
 * Статическое правило для продукта "Простой кредит".
 * Рекомендует кредитный продукт пользователям с высокими расходами.
 */
@Component
public class SimpleCreditRule implements RecommendationRuleSet {

    private static final Logger logger = LoggerFactory.getLogger(SimpleCreditRule.class);

    private static final UUID PRODUCT_ID = UUID.fromString("ab138afb-f3ba-4a93-b74f-0fcee86d447f");
    private static final String PRODUCT_NAME = "Простой кредит ";
    private static final String PRODUCT_TEXT = "Откройте мир выгодных кредитов с нами!\n\nИщете способ быстро и без лишних хлопот получить нужную сумму? Тогда наш выгодный кредит — именно то, что вам нужно! Мы предлагаем низкие процентные ставки, гибкие условия и индивидуальный подход к каждому клиенту.\n\nПочему выбирают нас:\n\nБыстрое рассмотрение заявки. Мы ценим ваше время, поэтому процесс рассмотрения заявки занимает всего несколько часов.\n\nУдобное оформление. Подать заявку на кредит можно онлайн на нашем сайте или в мобильном приложении.\n\nШирокий выбор кредитных продуктов. Мы предлагаем кредиты на различные цели: покупку недвижимости, автомобиля, образование, лечение и многое другое.\n\nНе упустите возможность воспользоваться выгодными условиями кредитования от нашей компании!";

    private final RecommendationRepository repository;

    public SimpleCreditRule(RecommendationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ProductRecommendation> evaluate(UUID userId) {
        logger.debug("Evaluating SimpleCreditRule for user: {}", userId);

        // Правило 1: Пользователь не использует продукты с типом CREDIT
        boolean hasCredit = repository.isUserOfProduct(userId, ProductType.CREDIT);
        if (hasCredit) {
            logger.debug("User {} already has CREDIT products", userId);
            return Optional.empty();
        }

        // Правило 2: Сумма пополнений по DEBIT > сумма трат по DEBIT
        BigDecimal debitDeposits = repository.getTransactionSum(userId, ProductType.DEBIT, TransactionType.DEPOSIT);
        BigDecimal debitWithdraws = repository.getTransactionSum(userId, ProductType.DEBIT, TransactionType.WITHDRAW);
        if (debitDeposits.compareTo(debitWithdraws) <= 0) {
            logger.debug("User {} deposits <= withdraws", userId);
            return Optional.empty();
        }

        // Правило 3: Сумма трат по DEBIT > 100 000 ₽
        if (debitWithdraws.compareTo(new BigDecimal("100000")) <= 0) {
            logger.debug("User {} withdraws <= 100000", userId);
            return Optional.empty();
        }

        logger.info("SimpleCreditRule matched for user: {}", userId);
        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}
