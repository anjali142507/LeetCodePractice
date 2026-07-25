package Arrays;

import java.util.ArrayList;
import java.util.List;

public class MajorityElement3O {
    public static List<Integer> majorityElement(int v[]){
        int n = v.length;
        int ele1 = Integer.MIN_VALUE;
        int ele2 = Integer.MIN_VALUE;
        int count = 0, count1 = 0;
        // applying the Extended Boyer Moore's Voting Algorithm:
        for(int i = 0 ; i <n; i++) {
            if (count == 0 && v[i] != ele2) {
                count = 1;
                ele1 = v[i];
            } else if (count1 == 0 && v[i] != ele1) {
                count1 = 1;
                ele2 = v[i];
            } else if (v[i] == ele1) {
                count++;
            } else if (v[i] == ele2) {
                count1++;
            } else {
                count--;
                count1--;
            }
        }
        List<Integer> ls = new ArrayList<>();
            int cnt = 0 , cnt1 = 0;
            for(int i = 0; i < n; i++){
                if(ele1 == v[i]){
                    cnt++;
                }else if(ele2 == v[i]){
                    cnt1++;
                }
            }
            int mini = (int)(n/3) + 1;
            if(cnt >= mini){
                ls.add(ele1);
            }
            if(cnt1 >= mini){
                ls.add(ele2);
            }
        // if it is told to sort the answer array:
        //Collections.sort(ls); //TC --> O(2*log2) ~ O(1);
        return ls;
    }
    public static void main(String[] args) {
        int v [] = {11,33,33,11,33,11};
        List<Integer> ans = majorityElement(v);
        for(int i : ans){
            System.out.print(i + " ");
        }
    }
}