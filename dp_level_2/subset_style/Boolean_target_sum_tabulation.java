
package dp_level_2.subset_style;

import java.util.Arrays;


public class Boolean_target_sum_tabulation {
    static Boolean dp[][];
    public static void main(String[] args) {
          int a[] = {1, 2, 7, 8, 10};
        int target = 10;
        int n = a.length;
        dp=new Boolean[target+1][n+1];
     for(int i=0;i<dp.length;i++){
         Arrays.fill(dp[i],null);
     }
       
        Boolean ans = ways(a, target, n);
        System.out.println(ans);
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
