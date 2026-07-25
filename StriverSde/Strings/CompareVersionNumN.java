package Strings;
/*TC -  O(max(m, n)),
SC-  O(max(m, n))
 */
public class CompareVersionNumN {
    public static int compareVersion(String version1, String version2) {
        String v1[] = version1.split("\\.");
        String v2[] = version2.split("\\.");
        int len = Math.max(v1.length, v2.length);

        for (int i = 0; i < len; i++) {
            int num1 = 0;
            int num2 = 0;
            if (i < v1.length) {
                num1 = Integer.parseInt(v1[i]);
            }
            if (i < v2.length) {
                num2 = Integer.parseInt(v2[i]);
            }
            if (num1 > num2) {
                return 1;
            } else if (num2 > num1) {
                return -1;
            } // else continue to next index:
        }
        return 0; // All parts are equal:
    }

    public static void main(String[] args) {
        String version1 = "1.2";
        String version2 = "1.10";
        System.out.println(compareVersion(version1,  version2));
    }
}
