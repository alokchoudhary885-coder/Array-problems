
public class ReversePairs {
    static int count(int[] a) {
        return sort(a, 0, a.length - 1);
    }

    static int sort(int[] a, int l, int r) {
        if (l >= r) return 0;

        int m = l + (r-l)/2;
        int ans = sort(a,l,m) + sort(a,m+1,r);

        int j = m+1;
        for (int i=l; i<=m; i++) {
            while (j<=r && (long)a[i] > 2L*a[j]) j++;
            ans += j-(m+1);
        }

        int[] temp = new int[r-l+1];
        int i=l; j=m+1; int p=0;

        while(i<=m && j<=r)
            temp[p++] = a[i]<=a[j] ? a[i++] : a[j++];

        while(i<=m) temp[p++]=a[i++];
        while(j<=r) temp[p++]=a[j++];

        System.arraycopy(temp,0,a,l,temp.length);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(count(new int[]{1,3,2,3,1}));
    }
}
