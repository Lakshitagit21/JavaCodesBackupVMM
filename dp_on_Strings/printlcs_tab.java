package dp_on_Strings;

public class printlcs_tab {

    static String dp[][];

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace"));
    }

    public static String longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        dp = new String[m + 1][n + 1];
        return printlcs(text1, text2, m, n);
    }

    static String printlcs(String s1, String s2, int m, int n) {
        int i, j;
        for (j = 0; j <= n; j++) {
            dp[0][j] = "";
        }
        for (i = 0; i <= m; i++) {
            dp[i][0] = "";
        }

        dp[0][0] = "";

        for (i = 1; i <= m; i++) {
            for (j = 1; j <= n; j++) {
                int index1 = i - 1, index2 = j - 1;
                if (s1.charAt(index1) == s2.charAt(index2)) {
                    dp[i][j] = dp[i-1][j-1] + s1.charAt(index1);
                } else {
                    String ans1 = dp[i-1][j];
                    String ans2 = dp[i][j-1];

                    dp[i][j] = (ans1.length() > ans2.length()) ? ans1 : ans2;
                }
            }

        }
        return dp[m][n];
    }

}
