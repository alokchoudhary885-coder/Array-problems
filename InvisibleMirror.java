
public class InvisibleMirror {
    public static void main(String[] args) {
        int[] arr = {2, 4, 99, 2, 3};

        long suffixProduct = 1;
        int zeroCount = 0;
        long leftSum = 0;

        for (int num : arr) {
            if (num == 0) zeroCount++;
            else suffixProduct *= num;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) zeroCount--;
            else suffixProduct /= arr[i];

            long rightProduct =
                zeroCount > 0 ? 0 : suffixProduct;

            if (leftSum == rightProduct) {
                System.out.println("Mirror Index: " + i);
                return;
            }

            leftSum += arr[i];
        }

        System.out.println(-1);
    }
}
