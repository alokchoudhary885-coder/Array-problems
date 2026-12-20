public class MaxDifference {
    public static void main(String[] args) {
        int[] arr = {2, 7, 1, 9, 5};
        int min = arr[0], maxDiff = 0;

        for (int i = 1; i < arr.length; i++) {
            maxDiff = Math.max(maxDiff, arr[i] - min);
            min = Math.min(min, arr[i]);
        }

        System.out.println(maxDiff);
    }
}