
import java.util.Scanner;

public class Q7_MissingNumber {
    public static int findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements in array (N - 1): ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter " + size + " distinct elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = findMissingNumber(arr);
        System.out.println("Missing Number: " + missing);
        sc.close();
    }
}
