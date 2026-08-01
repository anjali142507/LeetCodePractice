package Arrays;
//LeetCode : 485 Count Maximum Consecutive one's in the array
public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int [] nums){
        int n = nums.length;
        int count = 0 , max = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] == 1){
                count++;
            }else{
                count = 0;
            }
            max = Math.max(max, count);
        }
        return max;
    }

    public static void main(String[] args) {
        int nums[] = {1,1,0,1,1,1};
        MaxConsecutiveOnes m = new MaxConsecutiveOnes();
        System.out.println(m.findMaxConsecutiveOnes(nums));
    }
}
