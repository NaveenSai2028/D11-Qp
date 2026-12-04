import java.util.Scanner;

public class Q7_PalindromeValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int l = 0, r = s.length() - 1;
        boolean isPal = true;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                isPal = false;
                break;
            }
        }
        System.out.println(isPal ? "Palindrome" : "Not a Palindrome");
    }
}
