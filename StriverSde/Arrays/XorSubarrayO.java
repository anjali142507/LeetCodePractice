package Arrays;

import java.util.HashMap;
import java.util.Map;

public class XorSubarrayO {
    public static  int subarraysWithXorK(int arr[] , int k){
        int n = arr.length;
        int xr = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(xr, 1); //setting the value of 0.
        int count = 0;

        for(int i = 0; i < n; i++){
            //Prefix xor till index i:
            xr = xr ^ arr[i];
            //By formula: x = xr^k:
            int x = xr ^ k;
            // add the occurrence of xr^k to the count:
            if(map.containsKey(x)){
                count+=map.get(x);
            }
            // Insert the prefix xor till index i into the map:
            if(map.containsKey(xr)){
               map.put(xr, map.get(xr) + 1);
            }else{
                map.put(xr, 1);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr[] = { 4, 2, 2, 6, 4};
        int k = 6;
        int ans = subarraysWithXorK(arr, k);
        System.out.println(ans);
    }
}
