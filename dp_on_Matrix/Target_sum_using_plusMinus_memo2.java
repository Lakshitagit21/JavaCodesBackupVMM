/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_on_Matrix;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class Target_sum_using_plusMinus_memo2 {
     static int dp[][];
    static int offset=2000;
    public static void main(String[] args) {
       int nums[] = {1,1,1,1,1};
       int target = 3;
        System.out.println(findTargetSumWays(nums, target));
    }
     public  static int findTargetSumWays(int[] nums, int target) {
        dp=new int [nums.length+1][2*offset+1];
       for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
       }
        return ways(nums,target,nums.length);
    }
    static int ways(int a[],int target,int n){
        if(n==0){
            if(target==0)
            return dp[n][target+offset]=1;
            else
            return dp[n][target+offset]= 0;
        }
        else{
            if(dp[n][target+offset]!=-1){
                return dp[n][target+offset];
            }
            int ans1,ans2,index=n-1;
            ans1=ways(a,target-a[index],n-1);
            ans2=ways(a,target+a[index],n-1);
            return dp[n][target+offset]= ans1+ans2;
        }
    }
}

