
package dp_on_Strings;

public class printlcs_memo {
    static String dp[][];
    public static void main(String[] args) {
          System.out.println(longestCommonSubsequence("abcde", "ace"));
    }
    public static String longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
      dp=new String[m+1][n+1];
        return printlcs(text1, text2, m, n);
    }
    static String printlcs(String s1,String s2,int m,int n){
        if(m==0||n==0){
            return dp[m][n]="";
        }
        else{
            if(dp[m][n]!=null)
                return dp[m][n];
            
            int index1=m-1,index2=n-1;
            if(s1.charAt(index1)==s2.charAt(index2))
                return dp[m][n]= printlcs(s1, s2, m-1, n-1)+s1.charAt(index1);
            else{
                String ans1=printlcs(s1, s2, m-1, n);
                String ans2=printlcs(s1, s2, m, n-1);
                
                return dp[m][n]=(ans1.length()>ans2.length())?ans1:ans2;
            }
        }
    }
    
    
}
