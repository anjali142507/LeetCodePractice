package Strings;

public class LongestCommonPrefixO {
    public static String longestCommonPrefix(String strs[]){
        if(strs == null || strs.length == 0){
            return "";
        }
        int minLen = Integer.MAX_VALUE;
        for(String s : strs){
            minLen = Math.min(minLen, s.length());
        }

        int low = 0, high = minLen -1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(isCommonPrefix(strs , mid + 1)){
                low = mid + 1;
            }else{
                high =  mid -1;
            }
        }
        return strs[0].substring(0 , high + 1 );
    }
    public static boolean isCommonPrefix(String strs[] , int len){
        String prefix = strs[0].substring(0, len);
        for(int i = 1; i < strs.length; i++){
            if(!strs[i].startsWith(prefix)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str[] = {"flower", "fly","flow", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}

