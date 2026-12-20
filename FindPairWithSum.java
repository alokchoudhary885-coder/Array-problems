import java.util.HashSet;

public class FindPairWithSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        HashSet<Integer> set = new HashSet<>();

        for (int n : arr) {
            if (set.contains(target - n)) {
                System.out.println((target - n) + " " + n);
                return;
            }
            set.add(n);
        }

        System.out.println("No Pair");
    }
}