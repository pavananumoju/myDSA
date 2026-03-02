package Patterns.Arrays;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    // Core logic
    public static int[] solve(int[] nums) {

        int leftProduct = 1;
        int rightProduct = 1;
        int[] result = new int[nums.length];
        result[0] = 1;
        for(int i=1; i<nums.length;i++){
            leftProduct = leftProduct * nums[i - 1];
            result[i] = leftProduct;
        }
        System.out.println("currentProduct: "+ Arrays.toString(result));
        for(int i = nums.length-2; i >= 0;i--){
            rightProduct = rightProduct * nums[i + 1];
            result[i] = result[i] * rightProduct;
        }

        System.out.println("currentProduct: "+ Arrays.toString(result));
        return result;

    }

    public static void main(String[] args) {

        // Define test input(s)
        solve(new int[]{2, 3, 4, 5});

        // Call solve()

        // Print result
    }
}