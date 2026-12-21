
public class SilentMajorityFlip {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 1, 0};

        int ones = 0;

        for (int num : arr) {
            if (num == 1) ones++;
        }

        if (arr.length == 0) {
            System.out.println("Max Ones: 0");
            return;
        }

        int currGain = (arr[0] == 0) ? 1 : -1;
        int maxGain = currGain;

        for (int i = 1; i < arr.length; i++) {
            int val = (arr[i] == 0) ? 1 : -1;

            currGain = Math.max(val, currGain + val);
            maxGain = Math.max(maxGain, currGain);
        }

        System.out.println("Max Ones: " + (ones + maxGain));
    }
}
