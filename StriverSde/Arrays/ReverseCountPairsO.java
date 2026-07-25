package Arrays;

public class ReverseCountPairsO {
    public static void merge(int arr[], int low, int mid, int high) {
        int temp[] = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int idx = 0;
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                temp[idx++] = arr[left++];
            } else {
                temp[idx++] = arr[right++];
            }
        }
        while (left <= mid) {
            temp[idx++] = arr[left++];
        }
        while (right <= high) {
            temp[idx++] = arr[right++];
        }

        for (int i = 0; i < temp.length; i++) {
            arr[low + i] = temp[i];
        }
    }

    public static int mergeSort(int arr[], int low, int high) {
        int count = 0;
        if (low >= high) return 0;
        int mid = (low + high) / 2;
        count += mergeSort(arr, low, mid);
        count += mergeSort(arr, mid + 1, high);
        count += CountPairs(arr, low, mid, high);
        merge(arr, low, mid, high);

           return count;
    }
    public static int CountPairs(int arr[], int low , int mid , int high){
        int right = mid + 1;//always
        int count = 0;
        for(int i = low; i <= mid ; i++){
            while(right <= high && arr[i] > 2 * arr[right]) {
                right++;
            }
              count += (right- (mid+1));
        }
        return count;
    }

    public static void main(String[] args) {
        int[] a = {4, 1, 2, 3, 1};
        int n = 5;
        int count = mergeSort(a, 0 , n-1);
        System.out.println(count);
    }
}
