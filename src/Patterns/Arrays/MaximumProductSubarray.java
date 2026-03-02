package Patterns.Arrays;

public class MaximumProductSubarray {

    // Core logic
    public static int solve(int[] nums) {

        int maxProduct = nums[0];
        int maxSoFar = nums[0];
        int minSoFar = nums[0];
        for(int i = 1; i < nums.length; i++){

            if(nums[i] < 0){
                int temp = maxSoFar;
                maxSoFar = minSoFar;
                minSoFar = temp;
            }
            System.out.println("\nAt index: "+i+", maxSoFar = max("+nums[i]+","+ nums[i] * maxSoFar+"), minSoFar = min("+nums[i]+","+ nums[i] * minSoFar+")");
            maxSoFar = Math.max(nums[i], nums[i] * maxSoFar);
            minSoFar = Math.min(nums[i], nums[i] * minSoFar);
            maxProduct = Math.max(maxProduct, maxSoFar);

            System.out.println("At index: "+i+", maxSoFar = "+maxSoFar+", minSoFar = "+minSoFar);
        }
        return maxProduct;

    }

    public static void main(String[] args) {

        // Define test input(s)
        System.out.println(solve(new int[]{2,3,-2,4}));

        // Call solve()

        // Print result
    }
}