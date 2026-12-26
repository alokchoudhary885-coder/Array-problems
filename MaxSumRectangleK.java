
import java.util.*;

public class MaxSumRectangleK {
    public static int solve(int[][] a, int k) {
        int rows = a.length, cols = a[0].length;
        int ans = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] sums = new int[rows];

            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++)
                    sums[r] += a[r][right];

                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int prefix = 0;

                for (int x : sums) {
                    prefix += x;
                    Integer v = set.ceiling(prefix - k);

                    if (v != null)
                        ans = Math.max(ans, prefix - v);

                    set.add(prefix);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] a = {{1,0,1},{0,-2,3}};
        System.out.println(solve(a, 2));
    }
}
