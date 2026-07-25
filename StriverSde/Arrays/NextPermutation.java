package Arrays;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
// Find all possible permutations...
public class NextPermutation {
    public static List<Integer> nextGreaterpermutation(List<Integer> A, int n) {
        // Step 1 : Find the break or pivot point
        int index = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (A.get(i) < A.get(i + 1)) {
                index = i;
                break;
            }
        }
        //If break point doesn't exist
        if (index == -1) {
            //reverse the whole array
            Collections.reverse(A);
            return A;
        }
        //step 2 : Find the next greater element and swap it with arr[index]
        for (int i = n - 1; i > index; i--) {
            if (A.get(i) > A.get(index)) {
            int temp = A.get(i);
            A.set(i, A.get(index));
            A.set(index, temp);
            break;
        }
    }
        // step 3:  reverse the right half
        List<Integer> sublist = A.subList(index + 1, n);
        Collections.reverse(sublist);
        return A;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(new Integer[]{2, 1, 5, 4, 3, 0, 0}));
        int n = list.size();
        List<Integer> ans = nextGreaterpermutation(list, n);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
    }
}

