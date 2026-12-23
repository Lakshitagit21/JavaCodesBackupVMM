
package dp_level_1;

import java.util.Arrays;


public class fibo_tab {
  static long[] dp;
    public static void main(String[] args) {
        int n=44;
        dp=new long[n+1];
        Arrays.fill(dp,-1);
        
        long ans=fibo(n);
        System.out.println(ans);
    }
    static long fibo(int n){
        dp[1]=0;
      dp[2]=1;
        for(int i=3;i<=n;i++){
          
           dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}
