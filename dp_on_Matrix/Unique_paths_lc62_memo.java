package dp_on_Matrix;

import java.util.Arrays;

public class Unique_paths_lc62_memo {

    static int dp[][];

    public static void main(String[] args) {
        int m = 3;
        int n = 3;
        dp = new int[m][n];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(paths(m - 1, n - 1));
    }

    static int paths(int m, int n) {
        if (m == 0 && n == 0) {
            return dp[0][0]= 1;
        } else {
            if(dp[m][n]!=-1)
                return dp[m][n];
            int ans1 = 0, ans2 = 0;

            if (m > 0) {
                ans1 = paths(m - 1, n);
            }

            if (n > 0) {
                ans2 = paths(m, n - 1);
            }
            return dp[m][n]= ans1 + ans2;
        }
    }
}
