
package dp_level_1;

import java.util.Arrays;

public class rob_house_198 {
    static int dp[];
    public static void main(String[] args) {
        int nums[]={20,10,30,40};
        System.out.println(rob(nums));
        
    }
   static int rob(int a[]){
        int n=a.length;
        dp=new int [n+1];
        Arrays.fill(dp,-1);
        
        return maxProfit(a,n,"");
    }
   static int maxProfit(int a[],int n,String ans ){
       if(n==0) return dp[0]=0;
       else if(n==1) return dp[1]=a[0];
       else if(n==2) return dp[2]=Math.max(a[0],a[1]);
       else{
           if(dp[n]!=-1) return dp[n];
           else{
               int ans1=0,ans2=0;
               
               int i=n-1;
               ans1=a[i];
               
               //now jumps
               int tempmax=-1;
               for(int j=2;j<=n;j++){
                   int tempans=maxProfit(a, n-j, ans+a[i]+" ");
                   tempmax=Math.max(tempmax,tempans);
               }
               ans1+=tempmax;
               
               //dont include
               
               ans2=maxProfit(a, n-1, ans);
               
               return dp[n]=Math.max(ans1, ans2);
           }
       }
   }
   
    
}
