package Arrays;

import java.util.ArrayList;
import java.util.List;

public class MajorityElementn3N {
    public static List<Integer> majorityElement(int v[]){
        int n = v.length;
        List<Integer>ls = new ArrayList<>();
        for(int i = 0; i < n; i++){
                //checking if V[i] is not already a part of the answer:
                if(ls.size() == 0 || ls.get(0) != v[i]){
                    int count = 0;
                   for(int j = 0; j < n; j++){
                      if(v[i] == v[j]){
                          count++;
                      }
                }
                if(count >(n/3) ){
                    ls.add(v[i]);
                }
                if(ls.size() == 2){
                    break;
                }
            }
        }
        return ls;
    }

    public static void main(String[] args) {
        int v [] = {11,33,33,11,33,11};
        List<Integer> ans = majorityElement(v);
//        for(int i = 0; i < ans.size(); i++){
//            System.out.println(ans.get(i));
//        }
        for(int i : ans){
            System.out.print((i) + " ");
        }
    }
}
