import java.util.Scanner;

public class Program5_BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine().trim();

        long decimal = 0;
        long power = 1;

        for (int i = binary.length() - 1; i >= 0; i--) {
            char c = binary.charAt(i);
            if (c == '1') {
                decimal += power;
            } else if (c != '0') {
                System.out.println("Invalid binary number.");
                sc.close();
                return;
            }
            power *= 2;
        }

        System.out.println("Decimal equivalent: " + decimal);
        sc.close();
    }
}
