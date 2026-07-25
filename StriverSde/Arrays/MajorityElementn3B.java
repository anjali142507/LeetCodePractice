package Arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MajorityElementn3B {
    public static List<Integer> majorityElement(int v[]){
         int n = v.length;
        List<Integer> ls = new ArrayList<>();
        HashMap<Integer , Integer> map = new HashMap<>();
        // least occurrence of the majority element:
         int mini = (int)(n/3) + 1;
         for(int i = 0  ; i < n; i++){
             int value = map.getOrDefault(v[i], 0);
             map.put(v[i], value + 1);

             if(map.get(v[i]) == mini){
                 ls.add(v[i]);
             }
             if(ls.size() == 2){
                 break;
             }
         }
        return ls;
    }
    public static void main(String[] args) {
        int v [] = {11,33,33,11,33,11};
        List<Integer> ans = majorityElement(v);
        for(int i : ans){
            System.out.print((i) + " ");
        }
    }
}