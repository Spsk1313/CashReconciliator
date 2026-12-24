package src;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CashInput {

    private final Scanner scanner;

    public CashInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public static int parseQuantity(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    "Input cannot be null or blank.");
        }

        try {
            int quantity = Integer.parseInt(input.trim());

            if (quantity < 0) {
                throw new IllegalArgumentException(
                        "Please enter a non-negative integer.");
            }

            return quantity;

        } catch (NumberFormatException _) {
            throw new IllegalArgumentException(
                    "Please enter a non-negative integer.");
        }
    }

    public static BigDecimal parseAmount(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    "Input cannot be null or blank.");
        }

        try {
            BigDecimal amount = new BigDecimal(input.trim());

            if (amount.signum() < 0) {
                throw new IllegalArgumentException(
                        "Amount cannot be negative.");
            }

            return amount.setScale(
                    2, RoundingMode.UNNECESSARY);

        } catch (NumberFormatException | ArithmeticException _) {
            throw new IllegalArgumentException(
                    "Invalid monetary amount: " + input
                            + ".\nPlease enter a valid amount "
                            + "with only two decimal places.");
        }
    }

    public int getQuantity(String denomination) {

        while (true) {
            try {
                System.out.print(denomination + "s: ");

                return parseQuantity(scanner.nextLine());

            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public BigDecimal getAmount(String prompt) {

        while (true) {
            try {
                System.out.print(prompt);

                return parseAmount(scanner.nextLine());

            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public List<DenominationCount> getDenominations(
            BigDecimal[] denominations) {

        List<DenominationCount> counts = new ArrayList<>();

        for (BigDecimal denomination : denominations) {

            int quantity = getQuantity(
                    denomination.stripTrailingZeros()
                            .toPlainString());

            counts.add(
                    new DenominationCount(
                            denomination, quantity));
        }

        return counts;
    }

    public boolean shouldContinue() {

        System.out.print(
                "Type Y to continue or anything else to quit: ");

        return scanner.nextLine().equals("Y");
    }
}