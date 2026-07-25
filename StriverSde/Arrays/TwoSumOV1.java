package Arrays;

import java.util.Arrays;

public class TwoSumOV1 {
    public static String twoSum(int arr[], int  n ,int target){
        Arrays.sort(arr);
        int left =0 , right = n-1;
        while(left < right){
            int sum = arr[left] + arr[right];
            if(sum == target){
                return "YES";
            }
            else if(sum > target){
                right--;
            }else{
                left++;
            }
        }
        return "NO";
    }
    public static void main(String args[]){
        int arr[] = {2, 6, 5, 8 ,11};
        int n = arr.length;
        int target = 1;
        String ans = twoSum(arr , n , target);
        System.out.println(ans);
    }
}
