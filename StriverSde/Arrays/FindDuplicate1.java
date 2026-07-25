package Arrays;
import java.util.Arrays;
//using sorting - naive
//TC - O(nlogn + n) - O(nlogn)
//SC-O(1)
public class FindDuplicate1 {
    public static int findDuplicateEle(int arr[]){
        int n = arr.length;
        Arrays.sort(arr);
        for(int i = 0; i < n-1; i++){
            if(arr[i] == arr[i+1]){
             return arr[i];
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 3 , 2, 2};
        System.out.println(findDuplicateEle(arr));
    }
}
