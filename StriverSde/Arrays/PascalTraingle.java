package Arrays;

import java.util.ArrayList;
import java.util.List;

public class PascalTraingle {
    // n == row
    public static List<Integer>generateRow(int n){
        long ans = 1;
        List<Integer> ansRow = new ArrayList<>();
        ansRow.add(1);

//        for(int col = 1; col < row; col++ ){
//            ans = ans * (row- col);
//            ans = ans / col;

        for(int i = 1; i < n; i++){
            ans = ans * (n-i);
            ans = ans / i;
            ansRow.add((int)ans);
        }
        return ansRow;
    }
    public static List<List<Integer>>pascalTriangle(int n){
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            ans.add(generateRow(i));
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 5;
        List<List<Integer>> ans = pascalTriangle(n);
        for(int i = 0; i < n; i++){
            System.out.println(ans.get(i));
        }
    }
}