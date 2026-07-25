package DynamicProgramming;

public class DpIntroFib3 {
    public static int fib(int n) {
        // IF n is 0 return 0
        if (n == 0) return 0;
        //If n is 1 return 1
        if (n == 1) return 1;

        //prev2 stores fib(n-2)
        int prev2 = 0;
        //prev stores fib(n-1)
        int prev = 1;
        // curr stores current fib
        int curr = 0;


        //Loop from 2 to n
        for (int i = 2; i <= n; i++) {
            //calculate curr fib
            curr = prev + prev2;
            //update prev2
            prev2 = prev;
            //Update prev
            prev = curr;
        }
        //Return final answer
        return prev;
    }

    public static void main(String[] args) {
       int n = 10;
        System.out.println(fib(n));
    }
}
