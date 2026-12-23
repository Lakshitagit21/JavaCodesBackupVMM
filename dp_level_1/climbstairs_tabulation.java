
package dp_level_1;

import java.util.Arrays;


public class climbstairs_tabulation {
     static int dp[];
    public static void main(String[] args) {
       
        int n=5;
        dp=new int[n+1];
        Arrays.fill(dp, -1);
         System.out.println( climbstairs(n));
    }
    static int climbstairs(int n){
        dp[0]=1;
       dp[1]=1;
            
            for(int i=2;i<=n;i++){
                
              dp[i]=dp[i-1]+dp[i-2];
             }
             return dp[n];
        }
    
}
