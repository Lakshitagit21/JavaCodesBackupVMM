
package dp_level_2.subset_style;

import java.util.Arrays;

public class Boolean_target_sum_memo {
    static Boolean dp[][];

    public static void main(String[] args) {
        int a[] = {1, 2, 7, 8, 10};
        int target = 10;
        int n = a.length;
        dp = new Boolean[target + 1][n + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], null);
        }
        Boolean ans = ways(a, target, n, "");
        System.out.println(ans);
    }

    static Boolean ways(int a[], int target, int n, String ans) {
        if (target == 0) {
            return dp[0][n] = true;
        } else if (n == 0) {
            return dp[target][0] = false;
        } else {
            if (dp[target][n] != null) {
                return dp[target][n];
            } else {
                Boolean ans1 = false, ans2 = false;
                        int index = n - 1;
                if (target - a[index] >= 0) {
                    ans1 = ways(a, target - a[index], n - 1, ans + a[index] + " ");
                }

                ans2 = ways(a, target, n - 1, ans);
                return dp[target][n] = (ans1 || ans2);
            }

        }
    }

}
