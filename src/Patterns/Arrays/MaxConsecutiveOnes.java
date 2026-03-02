package Patterns.Arrays;

public class MaxConsecutiveOnes {

    // Core logic
    public static int solve(int[] nums) {

        int maxCount = 0;
        int counter = 0;
        for (int num : nums) {
            if (num == 1) {
                counter++;
            } else {
                counter = 0;
            }
            maxCount = Math.max(maxCount, counter);
        }
        return maxCount;

    }

    public static void main(String[] args) {

        // Define test input(s)
        System.out.println(solve(new int[] {1,1,0,1,1,1}));
        // Call solve()

        // Print result
    }
}