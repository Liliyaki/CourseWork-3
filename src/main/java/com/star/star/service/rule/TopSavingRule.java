package com.star.star.service.rule;

import com.star.star.model.ProductRecommendation;
import com.star.star.repository.RecommendationRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Component
public class TopSavingRule implements RecommendationRuleSet {

    private static final UUID PRODUCT_ID = UUID.fromString("59efc529-2fff-41af-baff-90ccd7402925");
    private static final String PRODUCT_NAME = "Top Saving";
    private static final String PRODUCT_TEXT = "Откройте свою собственную «Копилку» с нашим банком! «Копилка» — это уникальный банковский инструмент, который поможет вам легко и удобно накапливать деньги на важные цели. Больше никаких забытых чеков и потерянных квитанций — всё под контролем!\n\nПреимущества «Копилки»:\n\nНакопление средств на конкретные цели. Установите лимит и срок накопления, и банк будет автоматически переводить определенную сумму на ваш счет.\n\nПрозрачность и контроль. Отслеживайте свои доходы и расходы, контролируйте процесс накопления и корректируйте стратегию при необходимости.\n\nБезопасность и надежность. Ваши средства находятся под защитой банка, а доступ к ним возможен только через мобильное приложение или интернет-банкинг.\n\nНачните использовать «Копилку» уже сегодня и станьте ближе к своим финансовым целям!";

    private final RecommendationRepository repository;

    public TopSavingRule(RecommendationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ProductRecommendation> evaluate(UUID userId) {

        boolean hasDebit = repository.usesAnyProductWithType(userId, "DEBIT");
        if (!hasDebit) {
            return Optional.empty();
        }


        BigDecimal debitDeposits = repository.getDepositSumByProductType(userId, "DEBIT");
        BigDecimal savingDeposits = repository.getDepositSumByProductType(userId, "SAVING");

        boolean condition2 = debitDeposits.compareTo(new BigDecimal("50000")) >= 0 ||
                savingDeposits.compareTo(new BigDecimal("50000")) >= 0;
        if (!condition2) {
            return Optional.empty();
        }


        BigDecimal debitWithdraws = repository.getWithdrawSumByProductType(userId, "DEBIT");
        if (debitDeposits.compareTo(debitWithdraws) <= 0) {
            return Optional.empty();
        }

        // Все правила выполнены
        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}