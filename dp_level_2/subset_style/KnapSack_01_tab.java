
package dp_level_2.subset_style;

import java.util.Arrays;


public class KnapSack_01_tab {
    static int dp[][];
    public static void main(String[] args) {
        int wt[]={3,1,2,5,4};
        int val[]={10,90,30,70,40};
        int w=10;
        int n=wt.length;
        dp=new int[w+1][n+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(knapSack(w,wt,val,n));
    }
    static int knapSack(int w, int wt[], int val[] , int n){
        int i,j;
        //convert base cases
        //w=0, n is anything
        
        for(j=1;j<=n;j++){
            dp[0][j]=0;
        }
        //w is anything n=0;
        for(i=0;i<=w;i++){
            dp[i][0]=0;
        }
        //if both 0
        dp[w][n]=0;
        
        //now recursive logic
       //change w to i, n to j,fun() to dp[][]
       
     for( i=1;i<=w;i++){
         for(j=1;j<=n;j++){
            int index=j-1;
            int ans1=0, ans2=0;
            if(i-wt[index]>=0)
                ans1=val[index]+dp[i-wt[index]][j-1];
            
            ans2=dp[i][j-1];
            dp[i][j]= Math.max(ans1,ans2);
        }
        }
     return dp[w][n];
 }
}
