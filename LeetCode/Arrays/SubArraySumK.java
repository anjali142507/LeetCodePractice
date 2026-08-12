package Arrays;

import java.util.HashMap;

public class SubArraySumK {
    public int subarraySum(int nums[], int k) {
        int n = nums.length;

        int prefixSum = 0;
        int count = 0;
        HashMap<Integer, Integer> prefixSumCount = new HashMap<>();

        // Base case: prefix sum 0 has occurred once
        prefixSumCount.put(0, 1);

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            // Calculate the prefix sum that needs to be removed
            int remove = prefixSum - k;

            if (prefixSumCount.containsKey(remove)) {
                count += prefixSumCount.get(remove);
            }
            prefixSumCount.put(prefixSum, prefixSumCount.getOrDefault(prefixSum, 0) + 1);
        }
return count;
}

    public static void main(String[] args) {
        int nums[] = {3,1,2,4};
        int k = 6;
        SubArraySumK s = new SubArraySumK();
       int res =  s.subarraySum(nums, k);
        System.out.println(res);
    }
}
