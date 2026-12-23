
package dp_level_2.unbounded;

import java.util.Arrays;


public class coin_change_lc322_memo {
   static int dp[][];
    public static void main(String[] args) {
        int a[]={1,2,5};
        int amount=5;
        System.out.println(change(amount,a));
    }


    static int change(int amount, int[] coins) {
        dp=new int[amount+1][coins.length+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
         int ans= ways(coins,amount,coins.length);
        if(ans==Integer.MAX_VALUE-1) return -1;
        else return ans;
       
    }
  static  int ways(int a[],int target,int n){
        if(target==0){
            return dp[0][n]= 0;
        }
        else if(n==0){
            return dp[target][0]= Integer.MAX_VALUE-1;
        }
        else{
            if(dp[target][n]!=-1)
                return dp[target][n];
            else{
                int index=n-1,ans1=Integer.MAX_VALUE-1,ans2=Integer.MAX_VALUE-1;
            if(target-a[index]>=0)
            ans1=1+ways(a,target-a[index],n);

            ans2=0+ways(a,target,n-1);
            return dp[target][n]=Math.min(ans1, ans2);
            }
            
        }
}
}
    

