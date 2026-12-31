import java.util.Scanner;

public class Program8_TwosComplementVerify {
    static String addBinary(String a, String b) {
        StringBuilder res = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            res.append(sum % 2);
            carry = sum / 2;
        }
        return res.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String binary = sc.nextLine().trim();
        int n = binary.length();

        StringBuilder ones = new StringBuilder();
        for (int i = 0; i < n; i++) {
            ones.append(binary.charAt(i) == '0' ? '1' : '0');
        }

        String twos = addBinary(ones.toString(), "1");
        if (twos.length() > n) {
            twos = twos.substring(twos.length() - n);
        }

        String verification = addBinary(binary, twos);
        String truncated = verification.length() > n ? verification.substring(verification.length() - n) : verification;

        System.out.println("Original binary: " + binary);
        System.out.println("1's complement:  " + ones.toString());
        System.out.println("2's complement:  " + twos);
        System.out.println("Sum (raw):       " + verification);
        System.out.println("Sum (" + n + "-bit):     " + truncated);

        boolean valid = true;
        for (int i = 0; i < truncated.length(); i++) {
            if (truncated.charAt(i) != '0') {
                valid = false;
                break;
            }
        }
        System.out.println("Verification:    " + (valid ? "Passed (All zeros)" : "Failed"));
        sc.close();
    }
}
