
package dp_level_1;

import java.util.Arrays;


public class fibo_memoization {
    static long[] dp;
    public static void main(String[] args) {
        int n=44;
        dp=new long[n+1];
        Arrays.fill(dp,-1);
        
        long ans=fibo(n);
        System.out.println(ans);
    }
    static long fibo(int n){
        if(n==1) return dp[1]=0;
        if(n==2) return dp[2]=1;
        else{
            if(dp[n]!=-1) return dp[n];
            else return dp[n]=fibo(n-1)+fibo(n-2);
        }
    }
}
