
package dp_on_Strings;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class min_number_of_deletions_gfg {
     static int dp[][];
     public static void main(String[] args) {
         int  n = 7;
         String str = "aebcbda";
         System.out.println(minDeletions(str, n));
    }
   static int minDeletions(String str, int n)
    {
        // code here
        int ans=longestPalindromeSubseq(str);
        return n-ans;
    }
    
     public static int longestPalindromeSubseq(String s) {
       String rev=new StringBuffer(s).reverse().toString();
          int m = s.length();
        int n = rev.length();
        dp = new int[m + 1][n + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return LPS(s, rev, m, n);
    }
    
    static int LPS(String s1, String s2, int m, int n) {

        int i, j;
        for (j = 0; j <= n; j++) {
            dp[0][j] = 0;
        }
        for (i = 0; i <= m; i++) {
            dp[i][0] = 0;
        }
        dp[0][0] = 0;

        for (i = 1; i <= m; i++) {
            for (j = 1; j <= n; j++) {
                int index1 = i - 1, index2 = j - 1;
                if (s1.charAt(index1) == s2.charAt(index2)) {
                     dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                     dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp[m][n];

    }
}
