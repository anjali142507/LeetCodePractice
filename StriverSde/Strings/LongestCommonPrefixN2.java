package Strings;
//word by word - horizontal scanning
public class LongestCommonPrefixN2 {
    //Function to find the maximum length of common
    //Prefix between string s1 and s2
    public static int commonPrefix(String str1, String str2){
        int idx = 0;
        int len = Math.min(str1.length(), str2.length());

        //Compare s1 and s2
        while(idx < len && str1.charAt(idx) == str2.charAt(idx) ){
            idx++;
        }
        return idx;
    }
    //Function that returns the longest common prefix from the array of strings
    public static String longestCommonPrefix(String strs[]){
        String res = strs[0];
        for(int i = 1; i < strs.length; i++){
            int len = commonPrefix(res, strs[i]);
            res = res.substring(0, len);
        }
        return res;
    }
    public static void main(String[] args) {
        String str[] = {"flower", "fly","flow", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}
