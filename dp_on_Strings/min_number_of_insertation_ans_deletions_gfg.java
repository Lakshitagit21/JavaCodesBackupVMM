/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_on_Strings;

import java.util.Arrays;

public class min_number_of_insertation_ans_deletions_gfg {
     static int dp[][];
     public static void main(String[] args) {
        String str1 = "heap", str2 = "pea";
         System.out.println(minOperations(str1, str2));
    }
	public static int minOperations(String str1, String str2) 
	{ 
	    // Your code goes here
	     int m = str1.length();
        int n = str2.length();
        dp = new int[m + 1][n + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
       
	  int ans=LCS(str1,str2,str1.length(),str2.length());
	  int ans1=str1.length()-ans;
	   int ans2=str2.length()-ans;
	   return ans1+ans2;
	} 
	
    
    static int LCS(String s1, String s2, int m, int n) {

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

