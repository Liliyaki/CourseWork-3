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
 * Статическое правило для продукта "Top Saving".
 * Рекомендует накопительный продукт пользователям с активными дебетовыми операциями.
 */
@Component
public class TopSavingRule implements RecommendationRuleSet {

    private static final Logger logger = LoggerFactory.getLogger(TopSavingRule.class);

    private static final UUID PRODUCT_ID = UUID.fromString("59efc529-2fff-41af-baff-90ccd7402925");
    private static final String PRODUCT_NAME = "Top Saving ";
    private static final String PRODUCT_TEXT = "Откройте свою собственную «Копилку» с нашим банком! «Копилка» — это уникальный банковский инструмент, который поможет вам легко и удобно накапливать деньги на важные цели. Больше никаких забытых чеков и потерянных квитанций — всё под контролем!\n\nПреимущества «Копилки»:\n\nНакопление средств на конкретные цели. Установите лимит и срок накопления, и банк будет автоматически переводить определенную сумму на ваш счет.\n\nПрозрачность и контроль. Отслеживайте свои доходы и расходы, контролируйте процесс накопления и корректируйте стратегию при необходимости.\n\nБезопасность и надежность. Ваши средства находятся под защитой банка, а доступ к ним возможен только через мобильное приложение или интернет-банкинг.\n\nНачните использовать «Копилку» уже сегодня и станьте ближе к своим финансовым целям!";

    private final RecommendationRepository repository;

    public TopSavingRule(RecommendationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ProductRecommendation> evaluate(UUID userId) {
        logger.debug("Evaluating TopSavingRule for user: {}", userId);

        // Правило 1: Пользователь использует как минимум один продукт с типом DEBIT
        boolean hasDebit = repository.isUserOfProduct(userId, ProductType.DEBIT);
        if (!hasDebit) {
            logger.debug("User {} doesn't have DEBIT products", userId);
            return Optional.empty();
        }

        // Правило 2: Сумма пополнений по DEBIT >= 50 000 ИЛИ сумма пополнений по SAVING >= 50 000
        BigDecimal debitDeposits = repository.getTransactionSum(userId, ProductType.DEBIT, TransactionType.DEPOSIT);
        BigDecimal savingDeposits = repository.getTransactionSum(userId, ProductType.SAVING, TransactionType.DEPOSIT);

        boolean condition2 = debitDeposits.compareTo(new BigDecimal("50000")) >= 0 ||
                savingDeposits.compareTo(new BigDecimal("50000")) >= 0;
        if (!condition2) {
            logger.debug("User {} doesn't meet deposit threshold", userId);
            return Optional.empty();
        }

        // Правило 3: Сумма пополнений по DEBIT > сумма трат по DEBIT
        BigDecimal debitWithdraws = repository.getTransactionSum(userId, ProductType.DEBIT, TransactionType.WITHDRAW);
        if (debitDeposits.compareTo(debitWithdraws) <= 0) {
            logger.debug("User {} deposits <= withdraws", userId);
            return Optional.empty();
        }

        logger.info("TopSavingRule matched for user: {}", userId);
        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}