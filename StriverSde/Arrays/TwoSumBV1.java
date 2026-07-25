package Arrays;

import java.util.HashMap;

public class TwoSumBV1 {
    public static String twoSum(int arr[] , int n , int target){
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            int num = arr[i];
            int moreNeeded = target - num;
            if(map.containsKey(moreNeeded)){
                return "YES";
            }
            map.put(arr[i] , i);
        }
        return "NO";
    }
    public static void main(String args[]){
        int arr[] = {2, 6, 5, 8 ,11};
        int n = arr.length;
        int target = 14;
        String ans = twoSum(arr , n , target);
        System.out.println(ans);
    }
}
