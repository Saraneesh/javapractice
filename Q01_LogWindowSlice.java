import java.util.Arrays;


public class Q01_LogWindowSlice {

    public static double[] extractWindow(double[] samples, int start, int end) {
        if (samples == null || start < 0 || start > end) {
            throw new IllegalArgumentException(
                    "Invalid window bounds: start=" + start + ", end=" + end);
        }
       
        if (start >= samples.length) {
            return new double[end - start];
        }
        return Arrays.copyOfRange(samples, start, end);
    }

   
    public static double[] extractWindow(double[] samples, int start, int end, double sentinel) {
        double[] window = extractWindow(samples, start, end);
        int validCount = Math.max(0, Math.min(samples.length, end) - start);
        if (validCount < window.length) {
            Arrays.fill(window, validCount, window.length, sentinel);
        }
        return window;
    }

    public static void main(String[] args) {
        double[] samples = {12.5, 14.0, 15.5, 13.0};

        double[] normal = extractWindow(samples, 1, 3);
        System.out.println("Normal [1, 3): " + Arrays.toString(normal));

        double[] paddedZero = extractWindow(samples, 2, 7);
        System.out.println("Padded 0.0 [2, 7): " + Arrays.toString(paddedZero));

        double[] paddedSentinel = extractWindow(samples, 2, 7, -1.0);
        System.out.println("Padded -1.0 [2, 7): " + Arrays.toString(paddedSentinel));

        double[] allPadded = extractWindow(samples, 5, 8);
        System.out.println("Past end [5, 8): " + Arrays.toString(allPadded));

        try {
            extractWindow(samples, -1, 2);
            throw new AssertionError("Expected IllegalArgumentException for negative start");
        } catch (IllegalArgumentException expected) {
            System.out.println("Caught expected exception: " + expected.getMessage());
        }

        try {
            extractWindow(samples, 3, 1);
            throw new AssertionError("Expected IllegalArgumentException for start > end");
        } catch (IllegalArgumentException expected) {
            System.out.println("Caught expected exception: " + expected.getMessage());
        }
    }
}
