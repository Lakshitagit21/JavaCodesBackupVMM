
package dp_level_1;

import java.util.Arrays;


public class climbStairs_memo {
    static int dp[];
    public static void main(String[] args) {
        int n=4;
        dp=new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(climbstairs(n,""));
    }
    static int climbstairs(int n,String ans){
        if(n==0)
            return dp[0]=1;
        else{
            if(dp[n]!=-1)
                return dp[n];
            else{
            int ans1=0,ans2=0;
            if(n-1>=0)
              ans1= climbstairs(n-1,ans+1+" ");
            if(n-2>=0)
            ans2  =  climbstairs(n-2,ans+2+" ");
            
             return dp[n]=ans1+ans2;
             }
        }
    }
    
}
