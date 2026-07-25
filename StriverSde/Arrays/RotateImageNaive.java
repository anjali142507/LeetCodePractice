package Arrays;
//TC, SC = O(N* N) CLockwise - 90 deg
public class RotateImageNaive {
    public static int[][]rotate(int [][] matrix){
        int n = matrix.length;
        int ans[][] = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                ans[j][n-i-1] = matrix[i][j];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3},
                                {4, 5, 6},
                                 {7 , 8 ,9}};
        int ans[][] = rotate(matrix);
        for(int i = 0; i < ans.length; i++){
            for(int j = 0; j < ans[0].length; j++){
                System.out.print(ans[i][j] + " ");
            }
        System.out.println();
        }
    }
}
