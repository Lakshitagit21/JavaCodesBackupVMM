package dp_on_Matrix;

public class min_path_sum_lc64_tab_bottomup {

    static int dp[][];

    public static void main(String[] args) {
        int a[][] = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        int M = a.length;
        int N = a[0].length;
        dp = new int[M][N];

        System.out.println(mincost(a, M - 1, N - 1));
    }

    static int mincost(int a[][], int m, int n) {
        int i, j;
        for (i = 0; i <= m; i++) {
            for (j = 0; j <= n; j++) {

                if (i == 0 && j == 0) {
                    dp[0][0] = a[0][0];
                } else {
                    int up = Integer.MAX_VALUE / 2, left = up;
                    if (i > 0) {
                        up = a[i][j] + dp[i - 1][j];
                    }
                    if (j > 0) {
                        left = a[i][j] + dp[i][j - 1];
                    }

                    dp[i][j] = Math.min(up, left);
                }

            }

        }
        return dp[m][n];
    }
}
