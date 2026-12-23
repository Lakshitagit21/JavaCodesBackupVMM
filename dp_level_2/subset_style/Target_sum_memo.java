package dp_level_2.subset_style;

import java.util.Arrays;

public class Target_sum_memo {

    static int dp[][];

    public static void main(String[] args) {
        int a[] = {1, 2, 7, 8, 10};
        int target = 10;
        int n = a.length;
        dp = new int[target + 1][n + 1];
        for (int[] dp1 : dp) {
            Arrays.fill(dp1, -1);
        }
        int ans = ways(a, target, n, "");
        System.out.println(ans);
    }

    static int ways(int a[], int target, int n, String ans) {
        if (target == 0) {
            return dp[0][n] = 1;
        } else if (n == 0) {
            return dp[target][0] = 0;
        } else {
            if (dp[target][n] != -1) {
                return dp[target][n];
            } else {
                int ans1 = 0, ans2 = 0, index = n - 1;
                if (target - a[index] >= 0) {
                    ans1 = ways(a, target - a[index], n - 1, ans + a[index] + " ");
                }

                ans2 = ways(a, target, n - 1, ans);
                return dp[target][n] = (ans1 + ans2);
            }

        }
    }

}
