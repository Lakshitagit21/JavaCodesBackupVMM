
package dp_level_2.subset_style;

import java.util.Arrays;


public class Longest_increasing_subsequence_memo {
    static int dp[][];
    public static void main(String[] args) {
        //int a[]={10,9,2,5,3,7,101,18};
         int a[]={1,3,5,4,7};
        int n=a.length;
        dp=new int[n+1][n+1];
        for (int[] dp1 : dp) {
            Arrays.fill(dp1, -1);
        }
        System.out.println(LIS(a, n, n, ""));
    }
    static int LIS(int a[],int n,int prev_index,String ans){
        if(n==0){
            
            System.out.println(ans);
            return dp[0][prev_index]= 0;
        }
        else{
            if(dp[n][prev_index]!=-1){
                return dp[n][prev_index];
            }
            else{
                int index=n-1, ans1=0,ans2=0;
            if(prev_index==a.length || (a[index]<a[prev_index])){
                ans1=1+LIS(a, n-1,index,a[index]+" "+ans);
            }
            ans2=LIS(a, n-1, prev_index, ans);
            return dp[n][prev_index]=Math.max(ans1, ans2);
            }
            
        }
    }
    
}
