import java.util.Scanner;

public class Q4_DivisibleBy2And5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.print("Numbers between 1 and " + n + " divisible by both 2 and 5: ");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}
