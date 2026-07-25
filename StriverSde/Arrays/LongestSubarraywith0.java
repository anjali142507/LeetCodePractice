package Arrays;

public class LongestSubarraywith0 {
    public static int subarray(int [] arr){
        int max = 0;
        for(int i = 0; i < arr.length ;i++){
            int sum = 0;
            for(int j = i ; j < arr.length; j++){
                sum += arr[j];
                if(sum == 0){
                    max = Math.max(max , j - i + 1);
                }
            }
        }
     return max;
    }

    public static void main(String[] args) {
        int a[] = {9, -3, 3, -1, 6, -5};
        System.out.println(subarray(a));
    }
}
