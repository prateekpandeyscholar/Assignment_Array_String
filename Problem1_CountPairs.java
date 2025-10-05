import java.util.*;

public class Problem1_CountPairs {

    // Function to count pairs with difference k
    public static int countPairsWithDifference(int[] arr, int k) {
        // TODO: Implement your logic here
        return 0; // placeholder
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter difference k: ");
        int k = sc.nextInt();

        int result = countPairsWithDifference(arr, k);
        System.out.println("Number of pairs with difference " + k + ": " + result);

        sc.close();
    }
}
