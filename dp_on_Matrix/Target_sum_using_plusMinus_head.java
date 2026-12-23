
package dp_on_Matrix;

//leetcode 494
public class Target_sum_using_plusMinus_head {
    
    public static void main(String[] args) {
       int nums[] = {1,1,1,1,1};
       int target = 3;
        System.out.println(findTargetSumWays(nums, target));
    }
    public  static int findTargetSumWays(int[] nums, int target) {
        return ways(nums,target,nums.length);
    }
    static int ways(int a[],int target,int n){
        if(n==0){
            if(target==0)
            return 1;
            else
            return 0;
        }
        else{
            int ans1,ans2,index=n-1;
            ans1=ways(a,target-a[index],n-1);
            ans2=ways(a,target+a[index],n-1);
            return ans1+ans2;
        }
    }
}
