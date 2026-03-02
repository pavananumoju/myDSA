package Patterns.Arrays;

public class MaxSubarrayKadane {

    // Core logic
    public static void solve(int[] arr) {

        int currentSum = arr[0];
        int maxSum = arr[0];

        System.out.println("arr length: "+arr.length);
        for(int i=1; i<arr.length;i++){
            currentSum = currentSum + arr[i];
            System.out.println(i+", "+arr[i]+", "+currentSum+", "+Math.max(arr[i], currentSum));
            currentSum = Math.max(arr[i], currentSum);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println("Max Sum: "+maxSum);
    }

    public static void solve_2(int[] arr) {

        int currentSum = arr[0];
        int maxSum = arr[0];

        System.out.println("arr length: "+arr.length);
        for(int i=1; i<arr.length;i++){
            currentSum = currentSum + arr[i];
            System.out.println("i: "+i+", Max(current element: "+arr[i]+", current sum: "+currentSum+") = "+Math.max(arr[i], currentSum));
            currentSum = Math.max(arr[i], currentSum);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println("Max Sum: "+maxSum);
    }

    public static void main(String[] args) {

        // Define test input(s)
        int[] arr1 = {1, -2, 3, 4, -1, 2, -3};
        int[] arr2 = {-3,2,-1};

        // Call solve()
//        solve(arr1);
        solve_2(arr1);

        // Print result
    }
}