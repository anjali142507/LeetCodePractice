package Arrays;

import java.util.Arrays;

public class MergeSortedarrOp1 {
    public static void merge(long arr1[] , long arr2[] , int n , int m){
        int left = n-1;
        int right = 0;
        // Swap the elements until arr1[left] is smaller than arr2[right]:
        while(left >=0 && right < m){
            if(arr1[left] > arr2[right]){
                long temp = arr1[left];
                arr1[left] = arr2[right];
                arr2[right] = temp;
                left--;
                right++;
            }else{
                break;
            }
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
    }
    public static void main(String[] args) {
        long[] arr1 = {1, 4, 8, 10};
        long[] arr2 = {2, 3, 9};
        int n = 4, m = 3;
        merge(arr1, arr2, n , m);
        for(long ele: arr1){
            System.out.print(ele + " ");
        }
        System.out.println();
        for(long ele2 : arr2){
            System.out.print(ele2 + " ");
        }
        System.out.println();
    }
}
