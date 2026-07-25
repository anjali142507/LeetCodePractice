package Arrays;

import java.util.Arrays;

public class LongestSeqB1 {
    public static int longestSeq(int arr[]){
        int n = arr.length;
        if (n == 0) {
            return 0;
        }
        Arrays.sort(arr);
        int lastSmaller = Integer.MIN_VALUE;
        int count = 0;
        int longest = 1;
        for(int i = 0; i < n; i++){
            if(arr[i]-1 == lastSmaller){
                count ++;
                lastSmaller = arr[i];
            }else if(arr[i] != lastSmaller){
                count = 1;
                lastSmaller = arr[i];
            }
            longest = Math.max(count , longest);
        }
        return longest;
    }
    public static void main(String args[]){
        int arr[] = {102 ,4,  100 , 1, 101, 3, 2, 1, 1};
        int ans = longestSeq(arr);
        System.out.println(ans);
    }
}
