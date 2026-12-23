
package dp_level_1;

import java.util.Arrays;


public class min_steps_to_reach_1 {
    
    static int dp[];
    
    public static void main(String[] args) {
        int n=1000;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(ways(n));
    }
    
   static int ways(int n){
        if(n==1)
            return dp[1]=0;
        else{
            int ans1=Integer.MAX_VALUE,ans2=Integer.MAX_VALUE,ans3=Integer.MAX_VALUE;
            if(dp[n]!=-1) 
             return dp[n];
            else{
            if(n-1>=1)
            ans1=1+ways(n-1);
            if(n%2==0)
                ans2=1+ways(n/2);
            if(n%3==0)
                ans3=1+ways(n/3);
            return dp[n]=Math.min(ans1, Math.min(ans2, ans3));
            
        }
        }
    }
    
}
