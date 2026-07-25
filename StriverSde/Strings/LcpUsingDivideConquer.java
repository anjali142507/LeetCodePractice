package Strings;

public class LcpUsingDivideConquer {

    // Function to find LCP between two strings:
    public static String commonPrefix(String str1, String str2) {
        int minLen = Math.min(str1.length(), str2.length());
        for (int i = 0; i < minLen; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return str1.substring(0, i); //Mismatch at index i:
            }
        }
        return str1.substring(0, minLen); //No mismatch in minLen chars:
    }

    // Divide and Conquer method:
    public static String findLCP(String strs[], int start, int end) {
        //Base Case : Only one string
        if (start == end) {
            return strs[start];
        }
        int mid = (start + end) / 2;
        String left = findLCP(strs, start, mid);
        String right = findLCP(strs, mid + 1, end);

        return commonPrefix(left, right);
    }

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        return findLCP(strs, 0, strs.length - 1);
    }

    public static void main(String[] args) {
        String str[] = {"flower", "fly","flow", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}
