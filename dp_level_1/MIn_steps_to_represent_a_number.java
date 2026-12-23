
package dp_level_1;

import java.util.Arrays;


public class MIn_steps_to_represent_a_number {
    static int dp[];
    public static void main(String[] args) {
        int n=10;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(ways(n)); 
    }
    static int ways(int n){
        if(n==0){
            return dp[0]=0;
        }
        else{
            if(dp[n]!=-1) 
                
                return dp[n];
            
            else{
                int limit=(int) Math.sqrt(n);
                int min=Integer.MAX_VALUE;
                
                for(int i=1;i<=limit;i++){
                    int steps=1+ways(n-(i*i));
                    min=Math.min(min, steps);
                }
                return dp[n]=min;
            }
        }
    }
}
