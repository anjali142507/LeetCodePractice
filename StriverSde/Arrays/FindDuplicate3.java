package Arrays;
//TC - O(N)
//Sc - O(1)
public class FindDuplicate3 {
    public static int findDuplicateEle(int arr[]){
        int slow = arr[0];
        int fast = arr[0];

        do{
            slow = arr[slow];
            fast = arr[arr[fast]];
        }while(slow != fast);

        fast = arr[0];
        while(slow != fast){
            slow = arr[slow];
            fast = arr[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 3 , 2, 2};
        System.out.println(findDuplicateEle(arr));
    }
}
