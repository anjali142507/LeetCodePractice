package Arrays;

public class CountPathN {
    public static int countPaths(int i , int j , int n , int m){
       if(i == n-1 && j == m-1){
           return 1;
       }
       if(i >= n || j >= m){
           return 0;
       }
       return countPaths(i+1, j , n, m) + countPaths(i , j + 1, n, m);
    }
    public static int uniquePath(int m , int n){

        return countPaths(0, 0, m , n);
    }

    public static void main(String[] args) {
        int totalCount = uniquePath(2, 3);
        System.out.println(totalCount);
    }
}
