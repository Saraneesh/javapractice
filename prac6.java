import java.util.Scanner;

public class Program6_HexEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.nextLine().trim().toUpperCase();

        if (hex.isEmpty()) {
            System.out.println("Invalid hexadecimal number.");
            sc.close();
            return;
        }

        char lastChar = hex.charAt(hex.length() - 1);
        int lastDigit;

        if (lastChar >= '0' && lastChar <= '9') {
            lastDigit = lastChar - '0';
        } else if (lastChar >= 'A' && lastChar <= 'F') {
            lastDigit = 10 + (lastChar - 'A');
        } else {
            System.out.println("Invalid hexadecimal digit.");
            sc.close();
            return;
        }

        if (lastDigit % 2 == 0) {
            System.out.println(hex + " represents an Even decimal value.");
        } else {
            System.out.println(hex + " represents an Odd decimal value.");
        }
        sc.close();
    }
}
