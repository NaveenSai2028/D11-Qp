import java.util.Scanner;

public class Q5_CountElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int posCount = 0, negCount = 0, zeroCount = 0;
        for (int num : arr) {
            if (num > 0) {
                posCount++;
            } else if (num < 0) {
                negCount++;
            } else {
                zeroCount++;
            }
        }

        System.out.println("Positive count: " + posCount);
        System.out.println("Negative count: " + negCount);
        System.out.println("Zero count: " + zeroCount);
        sc.close();
    }
}
