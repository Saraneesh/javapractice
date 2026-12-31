import java.util.Scanner;

public class Program2_SubtractBinary {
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

    static String padLeft(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length(); i < n; i++) sb.append('0');
        sb.append(s);
        return sb.toString();
    }

    static String twosComplement(String b) {
        StringBuilder ones = new StringBuilder();
        for (int i = 0; i < b.length(); i++) {
            ones.append(b.charAt(i) == '0' ? '1' : '0');
        }
        return addBinary(ones.toString(), "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number (minuend): ");
        String a = sc.nextLine().trim();
        System.out.print("Enter second binary number (subtrahend): ");
        String b = sc.nextLine().trim();

        int maxLen = Math.max(a.length(), b.length());
        a = padLeft(a, maxLen);
        b = padLeft(b, maxLen);

        String bTwos = twosComplement(b);
        if (bTwos.length() > maxLen) {
            bTwos = bTwos.substring(bTwos.length() - maxLen);
        } else {
            bTwos = padLeft(bTwos, maxLen);
        }

        String sum = addBinary(a, bTwos);
        if (sum.length() > maxLen) {
            String result = sum.substring(sum.length() - maxLen);
            System.out.println("Result: " + result);
        } else {
            String negMag = twosComplement(padLeft(sum, maxLen));
            if (negMag.length() > maxLen) {
                negMag = negMag.substring(negMag.length() - maxLen);
            }
            System.out.println("Result: -" + negMag);
        }
        sc.close();
    }
}
