/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_level_1;

import java.util.Arrays;


public class jump_game_2_tab {
     static int dp[];
    
    public static void main(String[] args) {
        int nums[]={2,3,0,1,4};
        int n=nums.length;
        dp= new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(jump(nums));
    }
   static int jump(int nums[]){
        int n=nums.length;
        dp[n-1]=0;
     
      
           for(int i=n-2;i>=0;i--){
               int limit=nums[i];
               int min=Integer.MAX_VALUE/2;
               for(int j=1;j<=limit;j++){
                   if(i+j<=n-1){
                       int temp=1+dp[i+j];
                       min=Math.min(min,temp);
                   }
                  
                   
               }
               dp[i]=min;
           }
           return dp[0];
       }
}

