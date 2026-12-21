
public class DominoChain {
    public static void main(String[] args) {
        int[] arr = {5, 6, 5, 4, 8, 9, 10, 9, 8, 7};

        int maxLen = 0;
        int currLen = 0;

        for (int i = 0; i < arr.length; i++) {
            if (i == 0 ||
                Math.abs((long) arr[i] - arr[i - 1]) == 1) {
                currLen++;
            } else {
                currLen = 1;
            }

            maxLen = Math.max(maxLen, currLen);
        }

        System.out.println("Max Chain Length: " + maxLen);
    }
}