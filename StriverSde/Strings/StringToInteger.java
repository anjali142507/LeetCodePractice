package Strings;

public class StringToInteger {
    public static int myAtoi(String s){
        int sign = 1, res = 0 , idx = 0;

        //Ignore leading WhiteSpaces:
        while(idx < s.length() && s.charAt(idx) ==' '){
            idx++;
        }
        //Store the sign of number:
        if(idx < s.length() && (s.charAt(idx) == '-' || s.charAt(idx) == '+')){
            if(s.charAt(idx)== '-'){
                sign = -1;
            }
            idx++;
        }
        //Construct the Number digit by digit
        while(idx < s.length() && s.charAt(idx) >= '0' && s.charAt(idx) <= '9'){
            //Handling overflow/underflow test case
            //Integer.MAX_VALUE = 2,147,483,647 == 2^ 31- 1
            if(res > Integer.MAX_VALUE/10 || (res == Integer.MAX_VALUE/10 && s.charAt(idx) -'0' >7)){
                if(sign == 1){
                    return Integer.MAX_VALUE;
                }
//                Integer.MIN_VALUE = -2,147,483,648
                return Integer.MIN_VALUE;
            }
        /// Append current digit to the result:
        res = 10 * res + (s.charAt(idx++) -'0');
        }
        return res * sign;
    }
    public static void main(String[] args) {
        String s = "  -0012g4";
        System.out.println(myAtoi(s));
    }
}