package Arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestSeqO {
    public static int longestSeq(int arr[]){
        int n = arr.length;
        if (n == 0) {
            return 0;
        }
        int longest = 1;
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            set.add(arr[i]);
        }
        for(int it : set){
            // if 'it' is a starting number
            if(!set.contains(it -1 )){
                // find consecutive numbers
               int count = 1;
                int x = it;
                while(set.contains(x+1)){
                    x = x+1;
                    count++;
                }
                longest = Math.max(count , longest);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int arr[] = {102, 4, 100, 1, 101, 3, 2,1 ,1 };
        int ans = longestSeq(arr);
        System.out.println(ans);
    }
}
