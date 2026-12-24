package src;

import java.math.BigDecimal;

public class CashOutput {
    private CashOutput() {
        /* This utility class should not be instantiated */
    }

    private static final String BORDER = "=".repeat(36);
    private static final String DIVIDER = "-".repeat(36);

    private static final String ROW_FORMAT = "%-20s%16s%n";
    private static final String MONEY_FORMAT = "$%.2f";
    private static final String DENOMINATION_FORMAT = "%-7s x %d";

    public static void printHeading() {
        System.out.println("CASH RECONCILIATOR");
    }

    public static void printInputClosed() {
        System.out.println("\nInput closed. Exiting program.");
    }

    public static String formatSummary(CashSummary summary) {

        StringBuilder sb = new StringBuilder();

        sb.append(BORDER).append("\n");
        sb.append("            CASH SUMMARY\n");
        sb.append(BORDER).append("\n");

        sb.append(String.format(
                ROW_FORMAT, "DENOMINATION", "AMOUNT"));

        sb.append(DIVIDER).append("\n");

        for (DenominationCount count : summary.denominations()) {

            String denominationLabel = String.format(
                    DENOMINATION_FORMAT,
                    formatMoney(count.denomination()),
                    count.quantity());

            sb.append(String.format(
                    ROW_FORMAT,
                    denominationLabel,
                    formatMoney(count.amount())));
        }

        sb.append(DIVIDER).append("\n");

        appendMoneyRow(sb, "COUNTED CASH",
                summary.countedCash());

        appendMoneyRow(sb, "OPENING FLOAT",
                summary.openingFloat());

        appendMoneyRow(sb, "NET CASH SALES",
                summary.netCashSales());

        appendMoneyRow(sb, "EXPECTED CASH",
                summary.expectedCash());

        sb.append(BORDER).append("\n");

        BigDecimal discrepancy = summary.discrepancy();

        int sign = discrepancy.signum();

        String difference = switch (sign) {
            case 0 -> "";
            case 1 -> "+";
            case -1 -> "-";
            default -> throw new AssertionError("Unexpected Signum");
        } + formatMoney(discrepancy.abs());

        sb.append(String.format(
                ROW_FORMAT,
                summary.status(),
                difference));

        sb.append(BORDER).append("\n");

        return sb.toString();
    }

    public static void printSummary(CashSummary summary) {
        System.out.print(formatSummary(summary));
    }

    private static String formatMoney(BigDecimal amount) {
        return String.format(MONEY_FORMAT, amount);
    }

    private static void appendMoneyRow(
            StringBuilder sb,
            String label,
            BigDecimal amount) {

        sb.append(String.format(
                ROW_FORMAT,
                label,
                formatMoney(amount)));
    }
}