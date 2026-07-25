package Arrays;
/*
TC - O(nlogn)
SC- O(n)
 */
public class CountInversionO {
    public static int merge(int arr[], int low , int mid , int high){
        int temp [] = new int [high - low + 1];
        int invCount = 0;
        int left = low;
        int right = mid+ 1;
        int idx = 0;
        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp[idx++] = arr[left++];
            }else{
                temp[idx++] = arr[right++];
                invCount += mid - left + 1;
            }
        }
        // if elements on the left half are still left //
        while(left <= mid){
            temp[idx++] = arr[left++];
        }
        //  if elements on the right half are still left //
        while(right <= high){
            temp[idx++] = arr[right++];
        }

        for(int i = 0; i <temp.length;i++ ){
             arr[low + i] = temp[i];
        }
        return invCount;
    }
    public static int mergeSort(int arr[], int low, int high){
        if(low < high){
            int mid = ( low + high ) / 2;
            int leftCount = mergeSort(arr, low, mid); //left half
            int rightCount = mergeSort(arr, mid + 1, high); //right half
            int invCount = merge(arr,low, mid, high);
            return invCount + leftCount + rightCount;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {5,3,2,1,4};
        int n = 5;
        System.out.println(mergeSort(arr, 0 ,  n-1));
    }
}
