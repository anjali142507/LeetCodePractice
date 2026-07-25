package Arrays;

import java.util.Arrays;

public class CountPathB {
    public static int countPath(int i , int j, int n, int m, int dp[][]){
        if(i == n-1 && j == m -1){
            return 1;
        }
        if(i >= n || j >= m){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        return dp[i][j] = countPath(i+1, j , n , m , dp) + countPath(i , j+1, n , m, dp);
    }
    public static int uniquePath(int m , int n){
        int dp[][] = new int[m + 1][n+ 1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return countPath(0 , 0 , n, m,  dp );
    }

    public static void main(String[] args) {
        int totalcount = uniquePath(2,3);
        System.out.println(totalcount);
    }
}
