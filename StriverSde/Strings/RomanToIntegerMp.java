package Strings;

import java.util.HashMap;

public class RomanToIntegerMp {
    public static int romanToInt(String s){
        HashMap<Character , Integer> map = new HashMap<>();
        map.put('I' , 1);
        map.put('V', 5);
        map.put('X',10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int res = 0;
        for(int i = 0; i < s.length(); i++){
        // If the current value is less than the next value, subtract current from next and add to res
            if(i+1 < s.length() && map.get(s.charAt(i))< map.get(s.charAt(i+1))){
                    res+=map.get(s.charAt(i+1)) - map.get(s.charAt(i));
                    //skip the next symbol
                i++;
            }else{
                // Otherwise, add the current value to res
                res+=map.get(s.charAt(i));
            }
        }
        return res;
    }
    public static void main(String[] args) {
        String s = "MCMIV";
        System.out.println(romanToInt(s));
    }
}
