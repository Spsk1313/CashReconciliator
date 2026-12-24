package src;

import java.math.BigDecimal;

public record DenominationCount(
        BigDecimal denomination,
        int quantity) {

    public BigDecimal amount() {
        return denomination.multiply(
                BigDecimal.valueOf(quantity));
    }
}