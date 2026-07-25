package DynamicProgramming;

//Using tabulation......
public class MaxSumNonAdjacent2 {
    public static int maxNonAdjacentSum(int [] arr){
        int n = arr.length;

        // If only one element, return it
        if(n == 1)return arr[0];

        //Initialize dp array
        int[] dp = new int [n];

        //Base case
        dp[0] = arr[0];

        //Compare first two elementss
        dp[1] = Math.max(arr[0] , arr[1]);

        //Iterate from index 2
        for(int i = 2; i < n; i++){
            //Take current & dp[i-2] or just dp[i-1]
            dp[i] = Math.max(arr[i] + dp[i-2], dp[i-1]);
        }
        //Return res from last index
        return dp[n-1];

    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 9};
        System.out.println(maxNonAdjacentSum(arr));
    }
}
