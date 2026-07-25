package Strings;

public class CountAndSayIter {
    public static String countAndSay(int n) {
        if (n == 1) { //base case:
            return "1";
        }
        String curr = "1";

        //start frm the second term ,  Build the sequence from 2 to n :
        for (int i = 2; i <= n; i++) {
            StringBuilder next = new StringBuilder();
            int cnt = 1;
            for (int j = 1; j < curr.length(); j++) {
                if (curr.charAt(j) == curr.charAt(j - 1)) {
                    cnt++;
                } else {
                    next.append(cnt).append(curr.charAt(j - 1));
                    cnt = 1;
                }
            }
            next.append(cnt).append(curr.charAt(curr.length() - 1));
            curr = next.toString();
        }
        return curr;
    }
        public static void main(String[] args) {
            int n = 6;
            System.out.println(countAndSay(n));
        }
    }

