package Arrays;
//O(N * N )
public class RotateImageOptimal {
    public static int [][] rotate(int[][] matrix){
        int n = matrix.length;
        //Transpose the array...
        //for(int i = 0; i < n; i++){
        //for(int j = 0; j < i; j++
        for(int i = 0; i < n-1; i++){
            for(int j = i+1; j < n; j++){
                //swap matrix[i][j] <=> matrix[j][i]
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        //Reverse each row of the matrix
        for(int i = 0; i < n; i++){
            int low = 0, high = n-1;
            while(low<high) {
                int temp = matrix[i][low];
                matrix[i][low] = matrix[i][high];
                matrix[i][high] = temp;
                low++;
                high--;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        int matrix [][] = {{1, 2, 3},
                                 {4, 5, 6},
                                 {7 , 8 , 9}};
        int ans[][] =  rotate(matrix);
          for(int i = 0; i < ans.length; i++){
              for(int j = 0; j < ans[0].length; j++){
                  System.out.print(ans[i][j] + " ");
              }
              System.out.println();
          }
    }
}
