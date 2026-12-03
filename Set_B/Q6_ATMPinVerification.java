
import java.util.Scanner;

public class Q6_ATMPinVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int STORED_PIN = 1234;
        final int MAX_ATTEMPTS = 3;

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter your 4-digit ATM PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == STORED_PIN) {
                System.out.println("Access Granted");
                sc.close();
                return;
            } else {
                int remaining = MAX_ATTEMPTS - attempt;
                if (remaining > 0) {
                    System.out.println("Incorrect PIN. Remaining attempts: " + remaining);
                } else {
                    System.out.println("Account Temporarily Locked");
                }
            }
        }
        sc.close();
    }
}
