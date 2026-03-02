package Patterns.Arrays;

public class MaxProfit {

    // Core logic
    public static int maxProfit(int[] prices) {
        int current = prices[0];
        int minSoFar = prices[0];
        int maxProfit = 0;
        for(int i=1; i<prices.length;i++){
            int currentProfit = prices[i] -  minSoFar;
            maxProfit = Math.max(maxProfit, currentProfit);
            minSoFar = Math.min(minSoFar, prices[i]);
        }
        return maxProfit;
    }

    public static void main(String[] args) {

        // Define test input(s)
        int[] range = {7,4,2,1,3,5};
        System.out.println("MaxProfit: "+maxProfit(range));

        // Call solve()

        // Print result
    }
}
