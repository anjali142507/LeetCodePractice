package Arrays;

import java.util.HashMap;

public class TwoSumBV2 {
    public static int [] twoSum(int arr[] , int n , int target){
        HashMap<Integer , Integer> map = new HashMap<>();
        int ans[] = new int[2];
        ans[0] = ans[1] = -1;
        for(int i = 0; i <n ; i++){
            int num = arr[i];
            int moreNeeded = target - num;
            if(map.containsKey(moreNeeded)){
                ans[0] = map.get(moreNeeded);
                ans[1] = i;
                return ans;
            }
            map.put(arr[i] , i);
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[] = {2, 6, 5, 8 , 11};
        int n = arr.length;
        int target = 14;
        int result [] = twoSum(arr, n , target);
        System.out.println("[" + result[0] +  "," + result[1] + "]");
    }
}

