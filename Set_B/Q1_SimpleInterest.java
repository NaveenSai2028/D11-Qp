import java.util.Scanner;

public class Q1_SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal Amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter Annual Interest Rate (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter Time (in years): ");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100.0;
        double totalRepayment = principal + simpleInterest;

        System.out.printf("Simple Interest: %.2f%n", simpleInterest);
        System.out.printf("Total Repayment Amount: %.2f%n", totalRepayment);
        sc.close();
    }
}
