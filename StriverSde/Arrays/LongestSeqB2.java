package Arrays;

import java.util.Arrays;

public class LongestSeqB2 {
    public static int longestSeq(int arr[] , int n){
        Arrays.sort(arr);
            int count = 1 , longest = 1;

            for(int i = 1; i < n; i++){
                if(arr[i] != arr[i-1]){
                    if(arr[i] == arr[i-1] + 1){
                        count++;
                    }else{
                        count = 1;
                    }
                    longest = Math.max(count , longest);
                }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] a = {100, 200, 1, 3, 2, 4};
        int n = a.length;
        System.out.println(longestSeq(a, n));
    }
}
