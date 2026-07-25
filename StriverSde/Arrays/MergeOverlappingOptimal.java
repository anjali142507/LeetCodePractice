package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
//
public class MergeOverlappingOptimal {
    //TC- O(NLogN) + O(N)
    //SC- O(N)
    public static List<List<Integer>> mergeOverlapping(int arr[][]){
        int n = arr.length;
        //Sort the given intervals:
        Arrays.sort(arr, new Comparator<int[]>() { //O(NLogN)
            @Override
            public int compare(int[] A, int[] B) {
                return A[0] - B[0];
            }
        });
        List<List<Integer>> ans = new ArrayList<>();
            for(int i = 0 ; i < n; i++){ //O(N)
                // if the current interval does not lie in the last interval:
                if(ans.isEmpty() || arr[i][0] > ans.get(ans.size()-1).get(1)){
                    ans.add(Arrays.asList(arr[i][0], arr[i][1]));
                }//if the current interval lies in the last interval:
                else{
                    ans.get(ans.size()-1).set(1, Math.max(ans.get(ans.size()-1).get(1),arr[i][1] ));
                }
        }
            return ans;
    }

    public static void main(String[] args) {
        int arr[][] = {{1,3},{2,6},{8,10},{15,18}};
        List<List<Integer>> ans = mergeOverlapping(arr);
        for(List<Integer> ele : ans){
            System.out.print("(" + ele.get(0) + ", " + ele.get(1) + ")" + " ");
        }
        System.out.println();
    }
}
