
package dp_level_2.subset_style;

import java.util.Arrays;


public class Count_the_subsets_with_given_diff_tab {
    static int dp[][];
    public static void main(String[] args) {
        int a[]={1,2,3,1,2};
        int k=1;
        int n=a.length;
       
        int sum=Arrays.stream(a).sum();
        int target1=(sum+k)/2;
        int target2=sum-target1;
          dp=new int[target1+1][n+1];
        for (int[] dp1 : dp) {
            Arrays.fill(dp1, -1);
        }
         int ans= ways(a, target1, n, "");
        System.out.println(ans);
        
    }
    static int ways(int a[],int target,int n,String ans){
        int i,j;
        for(j=0;j<=n;j++){
            dp[0][j]=1;
        }
             
      for(i=0;i<=target;i++){
           dp[i][0]=0;
      }
           
       dp[0][0]=1;
       for(i=1;i<=target;i++){
           for(j=1;j<=n;j++){
              
            int ans1=0,ans2=0, index=j-1;
            if(i-a[index]>=0)
               ans1= dp[i-a[index]][j-1];
            
           ans2= dp[i][j-1];
            dp[i][j]= (ans1+ans2);
         }
        }
       return dp[target][n];
    }
    
}
