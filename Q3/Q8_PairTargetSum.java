import java.util.*;

public class Q8_PairTargetSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        Set<Integer> seen = new HashSet<>();
        Set<Integer> usedFirst = new HashSet<>();
        for (int x : arr) {
            int comp = target - x;
            if (seen.contains(comp) && !usedFirst.contains(comp) && !usedFirst.contains(x)) {
                System.out.println("(" + comp + ", " + x + ")");
                usedFirst.add(comp);
                usedFirst.add(x);
            }
            seen.add(x);
        }
    }
}
