package DynamicProgramming;

import java.util.Arrays;

//Using Memoization
public class DPIntroFibo1 {
    public static int fib(int n, int[] dp) {
        // If base case return n
        if (n <= 1) return n;
        // If already computed, return stored value
        if (dp[n] != -1) return dp[n];
        // Otherwise compute and store
        dp[n] = fib(n - 1, dp) + fib(n - 2, dp);
        return dp[n];
    }
        public static void main(String args[]) {
            int n = 10;
            int[] dp = new int[n + 1];
            Arrays.fill(dp, -1);
            System.out.println(fib(n, dp));
        }
    }
