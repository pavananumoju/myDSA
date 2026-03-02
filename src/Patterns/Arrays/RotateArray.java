package Patterns.Arrays;

import java.util.Arrays;

public class RotateArray {

    // Core logic
    public static void solve(int[] nums, int k) {
        if(nums == null || nums.length == 0) return;
        k = k%nums.length;
        reverseArray(nums, 0, nums.length - 1);
        reverseArray(nums,0, k-1);
        reverseArray(nums,k, nums.length - 1);
    }
    private static void reverseArray(int[] nums, int startIndex, int endIndex) {
        System.out.println("Input Array: "+ Arrays.toString(nums));
        while(startIndex < endIndex){
            int temp = nums[startIndex];
            nums[startIndex] = nums[endIndex];
            nums[endIndex] = temp;
            startIndex++;
            endIndex--;
        }
        System.out.println("Output Array: "+ Arrays.toString(nums)+"\n");
    }

    public static void main(String[] args) {

        // Define test input(s)
        solve(new int[]{1,2,3,4,5,6,7}, 3);
        // Call solve()

        // Print result
    }
}