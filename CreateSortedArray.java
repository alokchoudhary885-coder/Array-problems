
public class CreateSortedArray {
    static final int MOD = 1000000007;

    static int solve(int[] a) {
        int max = 100001;
        int[] bit = new int[max+1];
        long ans = 0;

        for(int i=0;i<a.length;i++) {
            int x=a[i], less=0, greater=0;

            for(int j=x-1;j>0;j-=j&-j)
                less+=bit[j];

            int total=i;
            for(int j=x;j<=max;j+=j&-j)
                bit[j]++;

            greater=total;
            for(int j=x;j>0;j-=j&-j)
                greater-=bit[j];

            ans+=Math.min(less,greater);
            ans%=MOD;
        }
        return (int)ans;
    }

    public static void main(String[] args) {
        System.out.println(solve(new int[]{1,5,6,2}));
    }
}
