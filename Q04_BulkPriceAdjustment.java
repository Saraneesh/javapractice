import java.util.Arrays;
import java.util.stream.Collectors;

public class Q04_BulkPriceAdjustment {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {
        if (!Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("initialCapital must be finite: " + initialCapital);
        }
        if (factors == null) {
            throw new IllegalArgumentException("factors must not be null");
        }
        if (!Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("All factors must be finite");
        }
        if (factors.length == 0) {
            return new double[0];
        }

        double[] balances = Arrays.copyOf(factors, factors.length);
        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException("Cumulative balance overflowed to non-finite value");
        }
        return balances;
    }

 
    public static String formatBalances(double[] balances) {
        return Arrays.stream(balances)
                .mapToObj(val -> String.format("$%.2f", val))
                .collect(Collectors.joining(", ", "[", "]"));
    }

    public static void main(String[] args) {
        double initialCapital = 1000.0;
        double[] factors = {1.01, 0.99, 1.02};

        double[] balances = computeDailyBalances(initialCapital, factors);
        System.out.println("Factors (unchanged): " + Arrays.toString(factors));
        System.out.println("Balances: " + formatBalances(balances));

        double expected0 = 1000.0 * 1.01;
        double expected1 = expected0 * 0.99;
        double expected2 = expected1 * 1.02;
        if (Math.abs(balances[0] - expected0) > 1e-9
                || Math.abs(balances[1] - expected1) > 1e-9
                || Math.abs(balances[2] - expected2) > 1e-9) {
            throw new AssertionError("Balance mismatch");
        }
        System.out.println("All balance calculations passed.");
    }
}
