package dp_on_Matrix;

import java.util.Arrays;

public class Unique_paths_lc62_tab {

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
        int i,j;
         //r=0,c is anything 
        
        for(j=0;j<=n;j++){
            dp[0][j]=1;
        }
       //if c=0, r is anything 
       for(i=0;i<=m;i++){
           dp[i][0]=1;
       }
       //r=0,c=0
       
       dp[0][0]=1;
       
    for(i=1;i<=m;i++){
        for(j=1;j<=n;j++){
            
            int ans1 = 0, ans2 = 0;

            if (i > 0) {
                ans1 = dp[i-1][j];
            }

            if (j > 0) {
                ans2 = dp[i][j-1];
            }
             dp[i][j]= ans1 + ans2;
        }
        }
    return dp[m][n];
    }
}
