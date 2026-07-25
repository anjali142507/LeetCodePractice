package Strings;

import java.util.Stack;

public class ReverseWordsN {
    public static String reverseWords(String s) {
        Stack<String> st = new Stack<>();
        String str = "";
        s = s.trim() + " ";  //Trim leading/trailing spaces & add trailing space

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                if (!str.equals("")) {
                    st.push(str);
                    str = "";
                }
            } else {
                str += s.charAt(i);
            }
        }
        String ans = "";
        while (!st.isEmpty()) {
            ans += st.pop();
            if (!st.isEmpty()) {
                ans += " ";
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "Anjali Becomes an       Software Engineer";
        System.out.println(reverseWords(s));
    }
}