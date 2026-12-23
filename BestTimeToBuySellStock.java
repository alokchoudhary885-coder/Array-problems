public public class BestTimeToBuySellStock {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};
        int min = arr[0], profit = 0;

        for (int x : arr) {
            min = Math.min(min, x);
            profit = Math.max(profit, x - min);
        }

        System.out.println("Profit: " + profit);
    }
} BestTimeToBuySellStock {
    
}
