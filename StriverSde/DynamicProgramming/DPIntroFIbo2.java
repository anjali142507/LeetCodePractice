package DynamicProgramming;
//using tabulation
public class DPIntroFIbo2 {
    public static int fib(int n){
        // If n is 0 or 1, return n
        if( n <= 1) return 0;
        // If n is 0 or 1, return n
        int dp[] = new int[n+1];
        // Initialize base cases
        dp[0] = 0;
        dp[1] = 1;

        //Fill dp arrrrray iteratively
        for(int i = 2; i <=n; i++){
            dp[i] = dp[ i -1] + dp[i - 2];
        }
        //Return final ans
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(fib(n));
    }
}
