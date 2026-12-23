
package dp_on_Strings;

/**
 *
 * @author lakshitasodhi
 */
public class Longes_commom_subsequence_lc1143 {
    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace"));
    }
     public static int longestCommonSubsequence(String text1, String text2) {
        return lcs(text1, text2, text1.length(), text2.length());
    }
    static  int lcs(String s1,String s2,int m,int n){
         if(m==0||n==0)
             return 0;
         else{
             int i=m-1,j=n-1;
             if(s1.charAt(i)==s2.charAt(j)){
                 return 1+lcs(s1, s2, m-1, n-1);
             }
             else{
                 int ans1=lcs(s1, s2, m-1, n);
                 int ans2=lcs(s1, s2, m, n-1);
                 return Math.max(ans1,ans2);
             }
             
         }
     }
    
}
