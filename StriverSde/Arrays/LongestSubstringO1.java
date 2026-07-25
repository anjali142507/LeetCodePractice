package Arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringO1 {
    public static int longestLen(String str){
        if(str.length() == 0){
            return 0;
        }
        int maxAns = Integer.MIN_VALUE;
        Set<Character> set = new HashSet<>();
        int l = 0;
        for(int r = 0; r < str.length(); r++){
            if(set.contains(str.charAt(r))){ //if duplicate element is found
                while(l < r && set.contains(str.charAt(r))){
                    set.remove(str.charAt(l));
                    l++;
                }
            }
                set.add(str.charAt(r));
                maxAns = Math.max(maxAns, r - l + 1);
        }
        return maxAns;
    }

    public static void main(String[] args) {
        String str = "abcaabcdba";
        System.out.println(longestLen(str));
    }
}
