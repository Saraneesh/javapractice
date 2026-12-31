import java.util.Scanner;

public class Program7_MaxConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Binary: 0");
            System.out.println("Max consecutive 1s: 0");
            sc.close();
            return;
        }

        int temp = Math.abs(num);
        StringBuilder binary = new StringBuilder();
        int maxCount = 0;
        int currentCount = 0;

        while (temp > 0) {
            int bit = temp % 2;
            binary.append(bit);
            if (bit == 1) {
                currentCount++;
                if (currentCount > maxCount) {
                    maxCount = currentCount;
                }
            } else {
                currentCount = 0;
            }
            temp /= 2;
        }

        String binStr = binary.reverse().toString();
        if (num < 0) binStr = "-" + binStr;

        System.out.println("Binary: " + binStr);
        System.out.println("Max consecutive 1s: " + maxCount);
        sc.close();
    }
}
