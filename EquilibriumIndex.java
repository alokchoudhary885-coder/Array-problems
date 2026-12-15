
public class EquilibriumIndex {

    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};

        int total = 0, left = 0;

        for (int num : arr) total += num;

        for (int i = 0; i < arr.length; i++) {
            total -= arr[i];

            if (left == total) {
                System.out.println(i);
                return;
            }

            left += arr[i];
        }

        System.out.println(-1);
    }
}
