package src;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CashReconciliator {

    private static final BigDecimal[] DENOMINATIONS = {
            new BigDecimal("100.00"),
            new BigDecimal("50.00"),
            new BigDecimal("20.00"),
            new BigDecimal("10.00"),
            new BigDecimal("5.00"),
            new BigDecimal("2.00"),
            new BigDecimal("1.00"),
            new BigDecimal("0.25"),
            new BigDecimal("0.10"),
            new BigDecimal("0.05")
    };

    public static void main() {

        try (Scanner scanner = new Scanner(System.in)) {

            CashInput input = new CashInput(scanner);

            boolean quit = false;

            while (!quit) {

                CashOutput.printHeading();

                BigDecimal openingFloat = input.getAmount("Opening float: ");

                BigDecimal netCashSales = input.getAmount("Expected Net cash sales: ");

                List<DenominationCount> denominations = input.getDenominations(DENOMINATIONS);

                CashSummary summary = CashCalculator.calculate(
                        openingFloat,
                        netCashSales,
                        denominations);

                CashOutput.printSummary(summary);

                quit = !input.shouldContinue();
            }

        } catch (NoSuchElementException _) {
            CashOutput.printInputClosed();
        }
    }
}