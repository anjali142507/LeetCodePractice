package Arrays;

import java.util.*;

public class ThreeSumN {
    public static List<List<Integer>> triplet (int n , int arr[]){
        Set<List<Integer>> set = new HashSet<>();

        // check all possible triplets:
        for(int i = 0; i < n-2; i++){
            for(int j = i + 1; j < n-1; j++){
                for(int k = j + 1; k < n; k++){
                    if(arr[i] + arr[j] + arr[k] == 0){
                        List<Integer> temp = new ArrayList<>(Arrays.asList(arr[i], arr[j], arr[k]));
                        temp.sort(null);
                        set.add(temp);
                    }
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>(set);
        return  ans;
    }

    public static void main(String[] args) {
        int arr[] = {-1,0,1,2,-1,-4};
        int n = arr.length;
        List<List<Integer>> ans = triplet(n , arr);
        for(List<Integer> i : ans){
            System.out.print(i + " ");
        }
    }
}
