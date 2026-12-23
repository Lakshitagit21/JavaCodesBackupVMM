
package dp_level_1;

import java.util.Arrays;

public class rob_house_tab {
    static int dp[];
    public static void main(String[] args) {
        int nums[]={20,10,30,40};
        System.out.println(rob(nums));
        
    }
   static int rob(int a[]){
        int n=a.length;
        dp=new int [n+1];
        Arrays.fill(dp,-1);
        
        return maxProfit(a,n);
    }
   static int maxProfit(int a[],int n){
       dp[0]=0;
       dp[1]=a[0];
       dp[2]=Math.max(a[0],a[1]);
      
       for(int i=3;i<=n;i++){
           
               int ans1=0,ans2=0;
               
               int k=i-1;
               ans1=a[k];
               
               //now jumps
               int tempmax=-1;
               for(int j=2;j<=i;j++){
                   int tempans=maxProfit(a, i-j);
                   tempmax=Math.max(tempmax,tempans);
               }
               ans1+=tempmax;
               
               //dont include
               
               ans2=maxProfit(a, i-1);
               
                dp[i]=Math.max(ans1, ans2);
           }
       return dp[n];
       }
   }
   
    
