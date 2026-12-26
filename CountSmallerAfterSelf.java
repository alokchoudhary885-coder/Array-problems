
import java.util.*;

public class CountSmallerAfterSelf {
    static class Node {
        int val, index;
        Node(int v,int i) { val=v; index=i; }
    }

    static int[] ans;

    static void sort(Node[] a,int l,int r) {
        if(l>=r) return;

        int m=(l+r)/2;
        sort(a,l,m);
        sort(a,m+1,r);

        Node[] t=new Node[r-l+1];
        int i=l,j=m+1,p=0,right=0;

        while(i<=m && j<=r) {
            if(a[j].val<a[i].val) {
                t[p++]=a[j++];
                right++;
            } else {
                ans[a[i].index]+=right;
                t[p++]=a[i++];
            }
        }

        while(i<=m) {
            ans[a[i].index]+=right;
            t[p++]=a[i++];
        }
        while(j<=r) t[p++]=a[j++];

        System.arraycopy(t,0,a,l,t.length);
    }

    static int[] solve(int[] a) {
        Node[] n=new Node[a.length];
        ans=new int[a.length];

        for(int i=0;i<a.length;i++)
            n[i]=new Node(a[i],i);

        sort(n,0,n.length-1);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(
            solve(new int[]{5,2,6,1})));
    }
}
