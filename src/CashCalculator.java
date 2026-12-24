package src;

import java.math.BigDecimal;
import java.util.List;

public final class CashCalculator {
    private CashCalculator() {
        /* This utility class should not be instantiated */
    }

    public static CashSummary calculate(
            BigDecimal openingFloat,
            BigDecimal netCashSales,
            List<DenominationCount> denominations) {

        BigDecimal countedCash = BigDecimal.ZERO;

        for (DenominationCount denomination : denominations) {
            countedCash = countedCash.add(
                    denomination.amount());
        }

        return new CashSummary(
                openingFloat,
                netCashSales,
                countedCash,
                denominations);
    }
}