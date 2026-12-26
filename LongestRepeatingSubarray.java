
public class LongestRepeatingSubarray {
    static int solve(int[] a, int[] b) {
        int n=a.length, m=b.length;
        int[][] dp=new int[n+1][m+1];
        int ans=0;

        for(int i=n-1;i>=0;i--) {
            for(int j=m-1;j>=0;j--) {
                if(a[i]==b[j]) {
                    dp[i][j]=1+dp[i+1][j+1];
                    ans=Math.max(ans,dp[i][j]);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(solve(
            new int[]{1,2,3,2,1},
            new int[]{3,2,1,4,7}
        ));
    }
}
