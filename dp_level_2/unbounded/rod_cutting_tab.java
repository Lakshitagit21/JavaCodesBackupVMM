package dp_level_2.unbounded;

import java.util.Arrays;

public class rod_cutting_tab {

    static int dp[][];

    public static void main(String[] args) {
        int L = 8;
        int[] prices = {1, 5, 8, 9, 10, 17, 17, 20};
        int len[] = new int[L];
        for (int i = 0; i < L; i++) {
            len[i] = i + 1;
        }
        int n = prices.length;
        dp = new int[L + 1][n + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(cut(prices, L, L, len));
    }

    static int cut(int price[], int L, int n, int len[]) {
        int i, j;

       for(j=0;j<=n;j++) {
             dp[0][j] = 0;
        }  for(i=0;i<=L;i++) {
             dp[i][0] = 0;
        } 
        dp[0][0]=0;
        for(i=1;i<=L;i++){
            for(j=1;j<=n;j++)
        {
                int index = j - 1, ans1 = 0, ans2 = 0;
                if (i - len[index] >= 0) {
                    ans1 = price[index] + dp[i - len[index]][j];
                }

                ans2 = dp[i][j-1];
                 dp[i][j] = Math.max(ans1, ans2);
            }

        }
        return dp[L][n];
    }

}
