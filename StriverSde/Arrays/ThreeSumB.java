package Arrays;

import java.util.*;

public class ThreeSumB {
    public static List<List<Integer>> triplet (int arr[] , int n){
        Set<List<Integer>> set = new HashSet<>();

        for(int  i = 0; i < n; i++){
            HashSet<Integer>hashSet = new HashSet<>();
            for(int j = i+1; j < n; j++){
                //Calculate the 3rd element:
                int third = -(arr[i] + arr[j]);

                //Find the element in the set:
                if(hashSet.contains(third)){
                    List<Integer>temp = new ArrayList<>(Arrays.asList(arr[i] , arr[j], third));
                    temp.sort(null);
                    set.add(temp);
                }
                hashSet.add(arr[j]);
            }
        }
        List<List<Integer>>ans = new ArrayList<>(set);
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {-1,0,1,2,-1,-4};
        int n = arr.length;
        List<List<Integer>> ans = triplet(arr, n);
        for(List<Integer> i : ans){
            System.out.print(i + " ");
        }
    }
}

