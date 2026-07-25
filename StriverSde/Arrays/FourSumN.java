package Arrays;

import java.util.*;

public class FourSumN {
    public static List<List<Integer>> fourSum(int nums[] , int target){
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();

        for(int i = 0 ; i < n-3; i++){
            for(int j = i+1; j < n-2; j++){
                for(int k = j+1; k < n-1; k++){
                    for(int l = k+1 ; l < n; l++){
                        long sum = (long) nums[i]  + nums[j] + nums[k] + nums[l];
                        if(sum == target){
                            List<Integer> temp = new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                            temp.sort(null);
                            set.add(temp);
                        }
                    }
                }
            }
        }
        List<List<Integer>> ans = new ArrayList<>(set);
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 3, 4, 4, 2, 1, 2, 1, 1};
        int target = 9;
        List<List<Integer>> list = fourSum(nums, target);
        for(List<Integer> i : list){
            System.out.println(i);
        }
    }
}
