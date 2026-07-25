package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
//Arrays.sort(arr) -- O(nlogn)
public class SortAnarray012 {
    //O(N)
    public static void sortAnarray(ArrayList<Integer> list, int n ){
        int low = 0 , mid = 0 , high = n-1;
        while(mid <= high){
            if(list.get(mid) == 0){
                int temp = list.get(low);
                list.set(low ,  list.get(mid));
                list.set(mid, temp);
                low++;
                mid++;
            }else if(list.get(mid) == 1){
                mid++;
            }else{
                int temp = list.get(high);
                list.set(high, list.get(mid));
                list.set(mid, temp);
                high--;
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(new Integer[]{0, 2, 1,2, 0 , 1}));
        int n = list.size();
        sortAnarray(list, n);
        for(int i = 0 ; i < n; i++){
            System.out.print(list.get(i) + " ");
        }
    }
}
