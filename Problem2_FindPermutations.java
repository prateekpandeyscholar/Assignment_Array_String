import java.util.*;

public class Problem2_FindPermutations {

    // Function to find all starting indices of permutations of s in b
    public static List<Integer> findPermutations(String s, String b) {
        List<Integer> indices = new ArrayList<>();
        // TODO: Implement your logic here
        return indices;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter smaller string: ");
        String s = sc.next();

        System.out.print("Enter bigger string: ");
        String b = sc.next();

        List<Integer> result = findPermutations(s, b);

        System.out.println("Starting indices of permutations:");
        for (int index : result) {
            System.out.print(index + " ");
        }
        System.out.println();

        sc.close();
    }
}
