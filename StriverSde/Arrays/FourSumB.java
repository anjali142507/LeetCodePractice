package Arrays;

import java.util.*;

public class FourSumB {
    public static List<List<Integer>> fourSum(int nums[] , int target){
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                Set<Long> hset = new HashSet<>();
                for(int k = j + 1; k < n; k++){
                    long sum = (long)nums[i] + nums[j] + nums[k];
                    long fourth = (long) target - sum;

                    if(hset.contains(fourth)){
                        List<Integer> temp = new ArrayList<>(Arrays.asList(nums[i] , nums[j], nums[k], (int)fourth));
                        temp.sort(null);
                        set.add(temp);
                    }
                    // put the kth element into the hashset:
                    hset.add((long)nums[k]);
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
