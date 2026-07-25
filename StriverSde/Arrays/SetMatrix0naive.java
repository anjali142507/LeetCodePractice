package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class SetMatrix0naive {
    public static void markRow(ArrayList<ArrayList<Integer>> mat, int n ,  int i){
        for(int j = 0; j < n; j++){
            if(mat.get(i).get(j) != 0){
                mat.get(i).set(j, -1);
            }
        }
    }
    public static void markCol(ArrayList<ArrayList<Integer>> mat , int m , int j){
        for(int i = 0; i <m; i++){
            if(mat.get(i).get(j) != 0){
                mat.get(i).set(j, -1);
            }
        }
    }


    public static ArrayList<ArrayList<Integer>> setmatrixZero(ArrayList<ArrayList<Integer>> matrix  , int n , int m){
        for(int i = 0; i < n; i ++){
            for(int j = 0; j < m; j++){
                if(matrix.get(i).get(j)== 0){
                    markRow(matrix , n  , i);
                    markCol(matrix , m,  j);
                }
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(matrix.get(i).get(j) == -1){
                    matrix.get(i).set(j, 0);
                }
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        matrix.add(new ArrayList<>(Arrays.asList(1, 1, 1)));
        matrix.add(new ArrayList<>(Arrays.asList(1, 0 , 1)));
        matrix.add((new ArrayList<>(Arrays.asList(1, 1, 1))));

        int n = matrix.size();
        int m = matrix.get(0).size();

        ArrayList<ArrayList<Integer>>ans = setmatrixZero(matrix , n , m );
        for(ArrayList<Integer> ele : ans){
            System.out.println(ele);
        }
    }
}
