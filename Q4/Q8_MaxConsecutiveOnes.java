import java.util.Scanner;

public class Q8_MaxConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int count = 0, maxCount = 0;
        for (int x : arr) {
            if (x == 1) {
                count++;
                if (count > maxCount) maxCount = count;
            } else {
                count = 0;
            }
        }
        System.out.println(maxCount);
    }
}
