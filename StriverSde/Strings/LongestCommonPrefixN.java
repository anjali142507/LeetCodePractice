package Strings;
//Character by character - vertical Scan
public class LongestCommonPrefixN {
    public static String longestCommonPrefix(String strs[]) {
        if (strs == null || strs.length == 0 ) {
            return "";
        }
        // Find minimum length among all strings
        int minLen = Integer.MAX_VALUE;
        for (String s : strs) {
            minLen = Math.min(minLen, s.length());
        }
        String ans = "";

        // Vertical scan (character-by-character)
        for (int i = 0; i < minLen; i++) {
            char c = strs[0].charAt(i);
            boolean AllMatch = true;

            for (int j = 1; j < strs.length; j++) {
                if (strs[j].charAt(i) != c) {
                    AllMatch = false;
                    break;
                }
            }
            if (AllMatch) {
                ans += c;
            } else {
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String str[] = {"flower", "fly","flow", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}
