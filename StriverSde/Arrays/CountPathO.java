package Arrays;

public class CountPathO {
    public static int uniquePath(int m, int n) {
        int N = n + m - 2;
        int R = m - 1;
        double res = 1;
        for (int i = 1; i <= R; i++) {
            res = res * (N - R + i) / i;
        }
        return (int) res;
    }

    public static void main(String[] args) {
        int totalPaths = uniquePath(2,3);
        System.out.println(totalPaths);
    }
}
