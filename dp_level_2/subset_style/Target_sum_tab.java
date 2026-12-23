package dp_level_2.subset_style;

import java.util.Arrays;

public class Target_sum_tab {

    static int dp[][];

    public static void main(String[] args) {
        int a[] = {1, 2, 7, 8, 10};
        int target = 10;
        int n = a.length;
        dp = new int[target + 1][n + 1];
        for (int[] p : dp) {
            Arrays.fill(p, -1);
        }
        int ans = ways(a, target, n);
        System.out.println(ans);
    }

    static int ways(int a[], int target, int n) {
        int i, j;

        for (j = 1; j <= n; j++) {
             dp[0][j] = 1;
        }
        for (i = 1; i <= target; i++) {
             dp[i][0] = 0;
        }
        
        dp[0][0] = 1;
        
        for (i = 1; i <= target; i++) {
            for (j = 1; j <= n; j++) {
                //target to i,n to j, fun-> dp
                
    
                int ans1 = 0, ans2 = 0, index = j - 1;
                if (i - a[index] >= 0) {
                    ans1 = dp[i - a[index]][j - 1];
                }

                ans2 = dp[i][j-1];
                dp[i][j] = ans1 + ans2;
            }

        }
        return dp[target][n];
    }

}
