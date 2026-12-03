
import java.util.Arrays;
import java.util.Scanner;

public class Q7_ArrayLeftRotation {
    public static void rotateLeftByOne(int[] arr) {
        int n = arr.length;
        if (n <= 1) {
            return; // Handles empty or single-element array
        }

        int first = arr[0];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[n - 1] = first;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        rotateLeftByOne(arr);
        System.out.println("Rotated Array: " + Arrays.toString(arr));
        sc.close();
    }
}
