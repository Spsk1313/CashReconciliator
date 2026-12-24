package src;

import java.math.BigDecimal;
import java.util.List;

public record CashSummary(
        BigDecimal openingFloat,
        BigDecimal netCashSales,
        BigDecimal countedCash,
        List<DenominationCount> denominations) {

    public CashSummary {
        denominations = List.copyOf(denominations);
    }

    public BigDecimal expectedCash() {
        return openingFloat.add(netCashSales);
    }

    public BigDecimal discrepancy() {
        return countedCash.subtract(expectedCash());
    }

    public String status() {
        int sign = discrepancy().signum();
        return switch (sign) {
            case 0 -> "BALANCED";
            case 1 -> "OVER";
            case -1 -> "SHORT";
            default -> throw new AssertionError("Unexpected Signum");
        };
    }
}