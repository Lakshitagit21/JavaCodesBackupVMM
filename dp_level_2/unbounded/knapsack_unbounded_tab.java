
package dp_level_2.unbounded;

import java.util.Arrays;

public class knapsack_unbounded_tab {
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
        int i,j;
       for(j=0;j<=n;j++){
             dp[0][j]= 0;
        }
        for(i=0;i<=w;i++){
             dp[i][0]= 0;
        }
        dp[0][0]=0;
        
       
            for(i=1;i<=w;i++){
                for(j=1;j<=n;j++){
                int index=j-1;
                int ans1=0,ans2=0;
            
                if(i-wt[index]>=0){
                ans1= val[index]+dp[i-wt[index]][j];
               }
               ans2=dp[i][j-1];
            dp[i][j]= Math.max(ans1,ans2);
            }
            
        }
            return dp[w][n];
    }
    
    
}
