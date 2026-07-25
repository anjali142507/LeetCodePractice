package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PrintAllPermutations {
    public static void getPerms(List<Integer>nums , int idx , List<List<Integer>>ans){
        if(idx == nums.size()){
                ans.add(new ArrayList<>(nums));
                return;
        }
        for(int i = idx; i < nums.size(); i++){
            //swap idx place => ith element choice --swap idx with i
            Collections.swap(nums , idx , i);
            getPerms(nums , idx+1, ans); //recursion

            Collections.swap(nums , idx ,i );//backtracking
        }
    }

    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(Arrays.asList(1, 2 , 3));
        List<List<Integer>>ans = new ArrayList<>();
        getPerms(nums , 0 , ans);
        for(int i = 0 ; i < ans.size(); i++){
            System.out.print(ans.get(i)+ " ");
        }
    }
}
