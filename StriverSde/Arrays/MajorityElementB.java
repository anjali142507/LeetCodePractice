package Arrays;
/* Better Approach
TC - O(nlogn) + O(n) , worst case - O(n*n)
SC - O(n)
 */
import java.util.HashMap;
import java.util.Map;

/* Better Approach
O(N)
 */
public class MajorityElementB {
    public static int majorityElement(int [] v){
        int n = v.length;
        HashMap < Integer , Integer>map = new HashMap<>();
        //storing the elements with ocurrence:
        for(int i = 0; i < n; i++){
            int value = map.getOrDefault(v[i] , 0);
            map.put(v[i] , value + 1);
        }
        //searching for the majority element:
        for(Map.Entry<Integer, Integer> it: map.entrySet() ){
            if(it.getValue() > n/2){
                return it.getKey();
            }
        }
        return -1;
    }

    public static void main(String[] args) {
            int[] arr = {2, 2, 1, 1, 1, 2, 2};
            int ans = majorityElement(arr);
            System.out.println(ans);
        }
    }
