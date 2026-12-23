
package dp_level_2.unbounded;

import java.util.Arrays;

public class knapsack_unbounded_memo {
   static int dp[][];
     public static void main(String[] args) {
         int wt[]={1,50};
         
        int val[]={1,30};
        int w=100;
        int n=wt.length;
        dp=new int[w+1][n+1];
        for(int []  dp1:dp){
         Arrays.fill(dp1,-1);
     }
        System.out.println(  knapSack(w,wt,val,n));
    }

    private static int knapSack(int w, int[] wt, int[] val, int n) {
        if(w==0){
            return dp[0][n]= 0;
        }
        else if(n==0){
            return dp[w][0]= 0;
        }
        else{
            if(dp[w][n]!=-1){
                return dp[w][n];
            }
            else{
                int index=n-1;
                int ans1=0,ans2=0;
            
            if(w-wt[index]>=0){
                ans1= val[index]+knapSack(w-wt[index], wt, val, n);
            }
               ans2=knapSack(w, wt, val, n-1);
          return  dp[w][n]= Math.max(ans1,ans2);
            }
            
        }
    }
    
    
}
