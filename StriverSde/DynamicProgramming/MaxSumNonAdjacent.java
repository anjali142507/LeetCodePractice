package DynamicProgramming;

import java.util.Arrays;

//using memoization
public class MaxSumNonAdjacent {
    public static int solve(int arr[] , int i , int dp[]){
        //No element to pick
        if(i < 0) return 0;

        //Only one element
        if(i == 0) return arr[0];

        //Return memoized result
        if(dp[i] != -1) return dp[i];

        //pick current and move 2 back
        int pick = arr[i] + solve(arr , i - 2, dp);

        //Don't pick current , move 1 back
        int notPick = solve(arr , i - 1, dp);

        //Memoize and return result
        return dp[i] = Math.max(pick , notPick);
    }
    public static int maxNonAdjacentSum(int [] arr){
        int n = arr.length;

        //Initialize DP array
        int [] dp = new int [n];
        Arrays.fill(dp , -1);

        //Start Recursion
        return solve(arr , n- 1 , dp);
    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 9};

        // Print result
        System.out.println(maxNonAdjacentSum(arr));
    }
}
