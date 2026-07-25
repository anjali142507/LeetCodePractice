package Strings;
//CHARACTER BY CHARACTER
public class LcpUsingSbN {
         public static String longestCommonPrefix(String strs[]){
             if(strs == null || strs.length == 0){
                 return "";
             }
             int minLen = strs[0].length();
             for(String s : strs){
                 minLen = Math.min(minLen, s.length());
             }
             StringBuilder prefix = new StringBuilder();
             for(int i = 0; i < minLen; i++){
                 char ch = strs[0].charAt(i);
                 for(String s : strs){
                     if(s.charAt(i) != ch){
                         return prefix.toString();
                     }
                 }
                 prefix.append(ch);
             }
             return prefix.toString();
         }
    public static void main(String[] args) {
        String[] input = {"flower", "fly", "flow", "flight"};
        System.out.println(longestCommonPrefix(input));
    }
}
