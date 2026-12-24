public class PivotElement {
    public static void main(String[] args) {
        int[] arr = {1, 7, 3, 6, 5, 6};
        int right = 0, left = 0;

        for (int x : arr) right += x;

        for (int x : arr) {
            right -= x;

            if (left == right) {
                System.out.println(x);
                return;
            }
            left += x;
        }
        System.out.println(-1);
    }
}