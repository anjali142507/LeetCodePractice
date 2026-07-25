package Strings;

public class RomanToIntegerRL {
    public static int value(char r){
        if(r == 'I'){
            return 1;
        }  if(r == 'V'){
            return 5;
        }  if(r == 'X'){
            return 10;
        }  if(r == 'L'){
            return 50;
        }  if(r == 'C'){
            return 100;
        }  if(r == 'D'){
            return 500;
        }  if(r == 'M'){
            return 1000;
        }
        return -1;
    }
    public static int romanToInt(String s){
        int prev = 0;
        int total = 0;

        for(int i = s.length()-1; i >= 0 ; i--){
            int curr = value(s.charAt(i));

            if(curr < prev){
                total -= curr;
            }else{
                total += curr;
            }
            prev = curr;
        }
        return total;
    }
    public static void main(String[] args) {
        String s = "MCMIV";
        System.out.println(romanToInt(s));
    }
}
