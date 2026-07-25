package DynamicProgramming;

public class ClimbingStairs {
    public static void main(String args[]){
        //Number of which fibonacci is to be calculated
        int n = 3;

        //create dp array
        int dp[] = new int[n + 1];

        //base cases
        dp[0] = 0;
        dp[1] = 1;

        //bottom-up dynamic programming

        for(int i = 2; i <= n; i++){
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        // Print nth Fibonacci number
        System.out.println(dp[n]);
    }
}
