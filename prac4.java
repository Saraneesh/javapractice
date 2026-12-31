import java.util.Scanner;

public class Program4_BinaryAdditionOverflow {
    static String padLeft(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length(); i < n; i++) sb.append('0');
        sb.append(s);
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fixed bit size: ");
        int bitSize = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter first binary number: ");
        String a = padLeft(sc.nextLine().trim(), bitSize);
        System.out.print("Enter second binary number: ");
        String b = padLeft(sc.nextLine().trim(), bitSize);

        StringBuilder result = new StringBuilder();
        int carry = 0;

        for (int i = bitSize - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }

        String finalResult = result.reverse().toString();
        char signA = a.charAt(0);
        char signB = b.charAt(0);
        char signR = finalResult.charAt(0);

        boolean signedOverflow = (signA == signB) && (signR != signA);
        boolean unsignedOverflow = (carry == 1);

        System.out.println("Sum (" + bitSize + "-bit): " + finalResult);
        System.out.println("Carry out: " + carry);
        System.out.println("Signed Overflow: " + (signedOverflow ? "Yes" : "No"));
        System.out.println("Unsigned Overflow: " + (unsignedOverflow ? "Yes" : "No"));
        sc.close();
    }
}
