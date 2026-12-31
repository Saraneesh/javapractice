import java.util.Scanner;

public class Program3_DecimalToBinaryParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Binary: 0");
            System.out.println("Number of 1s: 0 (Even)");
            sc.close();
            return;
        }

        int temp = Math.abs(num);
        StringBuilder binary = new StringBuilder();
        int countOnes = 0;

        while (temp > 0) {
            int bit = temp % 2;
            binary.append(bit);
            if (bit == 1) countOnes++;
            temp /= 2;
        }

        String binStr = binary.reverse().toString();
        if (num < 0) binStr = "-" + binStr;

        System.out.println("Binary: " + binStr);
        System.out.println("Number of 1s: " + countOnes + (countOnes % 2 == 0 ? " (Even)" : " (Odd)"));
        sc.close();
    }
}
