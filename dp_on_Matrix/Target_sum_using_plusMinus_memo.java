
package dp_on_Matrix;

//leetcode 494

import java.util.Arrays;


//bottom up
public class Target_sum_using_plusMinus_memo {
    static int dp[][];
    static int offset=1000;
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
        return ways(nums,target,nums.length,0);
    }
    static int ways(int a[],int target,int n,int sum){
        if(n==0){
            if(target==sum)
            return dp[n][sum+offset]=1;
            else
            return dp[n][sum+offset]= 0;
        }
        else{
            if(dp[n][sum+offset]!=-1){
                return dp[n][sum+offset];
            }
            int ans1,ans2,index=n-1;
            ans1=ways(a,target,n-1,sum-a[index]);
            ans2=ways(a,target,n-1,sum+a[index]);
            return dp[n][sum+offset]= ans1+ans2;
        }
    }
}
