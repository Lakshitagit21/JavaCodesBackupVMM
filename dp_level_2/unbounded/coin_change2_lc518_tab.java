
package dp_level_2.unbounded;

import java.util.Arrays;


public class coin_change2_lc518_tab {
   
    static int dp[][];
 public static void main(String[] args) {
        int a[]={1,2,5};
        int amount=5;
         dp=new int[amount+1][a.length+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(change(amount,a));
    }
    public static int change(int amount, int[] coins) {
       
        return ways(coins, amount, coins.length);
    }

    static int ways(int a[], int target, int n) {
        int i, j;
        for (j = 0; j <= n; j++) {
            dp[0][j] = 1;
        }
        for (i = 0; i <= target; i++) {
            dp[i][0] = 0;
        }
        dp[0][0] = 1;
        for (i = 1; i <= target; i++) {
            for (j = 1; j <= n; j++) {
                int index = j - 1, ans1 = 0, ans2 = 0;
                if (i - a[index] >= 0)
                    ans1 = dp[i - a[index]][j];

                ans2 = dp[i][j-1];
                 dp[i][j] = ans1 + ans2;
            }
        }
        return dp[target][n];

    }
}
    