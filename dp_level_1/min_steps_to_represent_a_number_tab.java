
package dp_level_1;

import java.util.Arrays;


public class min_steps_to_represent_a_number_tab {
    static int dp[];
    public static void main(String[] args) {
        int n=10;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(ways(n)); 
    }
    static int ways(int n){
        dp[0]=0;
       
            for(int i=1;i<=n;i++){
                int limit=(int) Math.sqrt(i);
                int min=Integer.MAX_VALUE;
                
                for(int j=1;j<=limit;j++){
                    int steps=1+dp[i-(j*j)];
                    min=Math.min(min, steps);
                }
                 dp[i]=min;
            }
            return dp[n];
        }
    }
