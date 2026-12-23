package dp_level_2.unbounded;

import java.util.Arrays;

public class coin_change_lc322_tab {

    static int dp[][];

    public static void main(String[] args) {
        int a[] = {1, 2, 5};
        int amount = 5;
        System.out.println(change(amount, a));
    }

    static int change(int amount, int[] coins) {
        dp = new int[amount + 1][coins.length + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = ways(coins, amount, coins.length);
        if (ans == Integer.MAX_VALUE - 1) {
            return -1;
        } else {
            return ans;
        }

    }

    static int ways(int a[], int target, int n) {
        int i, j;
        for (j = 0; j <= n; j++) {
            dp[0][j] = 0;
        }
        for (i = 0; i <= target; i++) {
            dp[i][0] = Integer.MAX_VALUE - 1;
        }
        for (i = 1; i <= target; i++) {
            for (j = 1; j <= n; j++) {
                int index = j - 1, ans1 = Integer.MAX_VALUE - 1, ans2 = Integer.MAX_VALUE - 1;
                if (i - a[index] >= 0) {
                    ans1 = 1 + dp[i - a[index]][j];
                }

                ans2 = 0 + dp[i][j-1];
                 dp[i][j] = Math.min(ans1, ans2);
            }

        }
        return dp[target][n];
    }
}
