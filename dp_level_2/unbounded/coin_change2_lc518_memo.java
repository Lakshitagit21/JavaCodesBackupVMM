
package dp_level_2.unbounded;

import java.util.Arrays;


public class coin_change2_lc518_memo {
   
    static int dp[][];
    public static void main(String[] args) {
        int a[]={1,2,5};
        int amount=5;
         dp=new int[amount+1][a.length+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(change(amount,a));
    }

    static int change(int amount, int[] coins) {
       
        return ways(coins,amount,coins.length);
    }
   static int ways(int a[],int target,int n){
        if(target==0){
          return dp[0][n]=1;
        }
        else if(n==0){
         return   dp[target][0]= 0;
        }
        else{
            if(dp[target][n]!=-1){
                return dp[target][n];
            }
            else{
            int index=n-1,ans1=0,ans2=0;
            if(target-a[index]>=0)
            ans1=ways(a,target-a[index],n);

            ans2=ways(a,target,n-1);
             return dp[target][n]= ans1+ans2;
        }
        }

    }
}
    

