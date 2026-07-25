package Strings;

public class ReverseWordsS {
    public static String reverse(String s){
        s = s.trim().replaceAll("\\s+", " ");
        int left = 0;
        int right = s.length()-1;

        String temp = "";
        String ans = "";

        while(left <= right){
            char ch = s.charAt(left);
            if(ch != ' '){
                temp+=ch;
            }else if(ch == ' '){
                if(!ans.equals("")){
                    ans = temp + " " + ans;
                }else{
                    ans = temp;
                }
                temp = "";
            }
            left++;
        }

        if(!temp.equals("")){
            if(!ans.equals("")){
                ans = temp + " " + ans;
            }else{
                ans = temp;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = " Anjali Mali is an Software     Engineer";
        System.out.println(reverse(s));
    }
}
