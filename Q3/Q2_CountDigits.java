import java.util.Scanner;

public class Q2_CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int count = (n == 0) ? 1 : 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        System.out.println(count);
    }
}
