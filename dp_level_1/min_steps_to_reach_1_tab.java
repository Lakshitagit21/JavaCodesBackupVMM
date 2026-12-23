/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_level_1;

import java.util.Arrays;


public class min_steps_to_reach_1_tab {
     static int dp[];
    
    public static void main(String[] args) {
        int n=1000;
        dp=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(ways(n));
    }
    
   static int ways(int n){
         dp[1]=0;
     
         
         for(int i=2;i<=n;i++){
            int ans1=Integer.MAX_VALUE,ans2=Integer.MAX_VALUE,ans3=Integer.MAX_VALUE;
           
            if(i-1>=1)
            ans1=1+dp[(i-1)];
            if(i%2==0)
                ans2=1+dp[(i/2)];
            if(i%3==0)
                ans3=1+dp[(i/3)];
            dp[i]=Math.min(ans1, Math.min(ans2, ans3));
            
        }
         return dp[n];
        }
    }
