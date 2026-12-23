/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_level_1;

import java.util.Arrays;

public class jump_game_2_memo {
    static int dp[];
    
    public static void main(String[] args) {
        int nums[]={2,3,0,1,4};
        int n=nums.length;
        dp= new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(jump(nums,0));
    }
   static int jump(int nums[],int i){
        int n=nums.length;
        
       if(i==n-1) return dp[n-1]=0;
       else{
           if(dp[i]!=-1){
               return dp[i];
           }
           else{
               int limit=nums[i];
               int min=Integer.MAX_VALUE/2;
               for(int j=1;j<=limit;j++){
                   if(i+j<=n-1){
                       int temp=1+jump(nums,i+j);
                       min=Math.min(min,temp);
                   }
                  
                   
               }
               return dp[i]=min;
           }
       }
    }
    
}
