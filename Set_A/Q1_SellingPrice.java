import java.util.Scanner;

public class Q1_SellingPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price: ");
        double costPrice = sc.nextDouble();
        System.out.print("Enter Profit Percentage: ");
        double profitPercent = sc.nextDouble();

        double profitAmount = (costPrice * profitPercent) / 100.0;
        double sellingPrice = costPrice + profitAmount;

        System.out.printf("Total Selling Price: %.2f%n", sellingPrice);
        sc.close();
    }
}
