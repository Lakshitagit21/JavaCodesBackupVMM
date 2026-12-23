
package dp_level_2.subset_style;

import java.util.Arrays;

public class Equal_sum_partition {
     static boolean dp[][];
    public static void main(String[] args) {
        int a[]={1,5,11,5};
        
        System.out.println(canPartition(a));
    }
    static boolean canPartition(int a[]){
        
        int total=Arrays.stream(a).sum();
       
        if(total%2!=0) return false;
        else{
            int target=total/2;
            int n=a.length;
             dp=new boolean[target+1][n+1];
            return ways(a,  target,  n);
        }
    }
    static Boolean ways(int a[], int target, int n){
         int i,j;
       for(j=0;j<=n;j++)
           dp[0][j]=true;
        for(i=0;i<=target;i++)
            dp[i][0]=false;
        
        dp[0][0]=true;
        
        
        for(i=1;i<=target;i++){
            for(j=1;j<=n;j++){
            int index=j-1;
            boolean ans1=false, ans2=false;
            if(i-a[index]>=0)
                ans1=dp[i-a[index]][j-1];
            
            ans2=dp[i][j-1];
            
            dp[i][j]= ans1 || ans2;
        }
    }
        return dp[target][n];
    
}
    
}
