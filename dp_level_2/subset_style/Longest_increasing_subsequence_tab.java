package dp_level_2.subset_style;

import java.util.Arrays;

public class Longest_increasing_subsequence_tab {

    static int dp[][];

    public static void main(String[] args) {
        //int a[] = {10, 9, 2, 5, 3, 7, 101, 18};
        int a[]={1,3,5,4,7};
        int n = a.length;
        dp = new int[n + 1][n + 1];
        for (int[] dp1 : dp) {
            Arrays.fill(dp1, -1);
        }
        System.out.println(LIS(a, n, n, ""));
        System.out.println( "count = "+ Countmat(dp,LIS(a, n, n, "")));
        printmat(dp);
    }

    static int LIS(int a[], int n, int prev_index, String ans) {
        int i, j;
        for (j = 0; j <= n; j++) {

           // System.out.println(ans);
            dp[0][j] = 0;
        }
        dp[0][0] = 0;

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n; j++) {
                int index = i - 1, ans1 = 0, ans2 = 0;
                if (j == a.length || (a[index] < a[j])) {
                    ans1 = 1 + dp[i-1][index];
                }
                ans2 = dp[i-1][j];
                 dp[i][j] = Math.max(ans1, ans2);
            }

        }
        return dp[n][prev_index];
    }
    static int Countmat(int dp[][],int max){
        int c=0;
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[i].length;j++){
                if(dp[i][j]==max)
                c++;
            }
            
        }
        return c;
    }
    static void printmat(int dp[][]){
      
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[i].length;j++){
                System.out.print(dp[i][j]+"\t");
            }
            System.out.println("");
            
        }
        
    }

}
