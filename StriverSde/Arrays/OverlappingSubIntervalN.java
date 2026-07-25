package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
//TC - O(N*log N ) + O(2 * N)
//SC - O(N)
public class OverlappingSubIntervalN {
    public static List<List<Integer>>mergeOverlapping(int [][] arr){
        int n = arr.length;
        //sort the given intervals: O(nlogn)
        Arrays.sort(arr, new Comparator<int[]>() {
            @Override
            public int compare(int[] A, int[] B) {
                return A[0] - B[0];
            }
        });
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){ // 2n
            int start = arr[i][0];
            int end = arr[i][1];

            //skip all the merged intervals:
            if(!ans.isEmpty() && end <= ans.get(ans.size()-1).get(1)){
                continue;
            }
            //check the rest of the intervals:
            for(int j = i+1; j < n; j++){
                if(arr[j][0] <=end){
                    end = Math.max(end, arr[j][1]);
                }else{
                    break;
                }
            }
            ans.add(Arrays.asList(start, end));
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

