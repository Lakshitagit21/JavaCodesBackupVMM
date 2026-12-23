
package dp_level_1;

import java.util.Arrays;

public class coin_tower_game_tab {
    static int dp[];
    public static void main(String[] args) {
        int n=1000;
        int x=3;
        int y=4;
        dp=new int [n+1];
        Arrays.fill(dp,-1);
        System.out.println(predictWinner(n,x,y));
    }
   static  String predictWinner(int n,int x,int y){
       int ans=minsteps(n,x,y);
       System.out.println("min steps: "+ans);
       if(ans%2!=0)//odd
           return "A wins";
       else return "B wins";
       
       
   }
//   static int minsteps(int n,int x,int y){
//       if(n==0)
//           return 0;
//       if(n==1||n==x||n==y){
//           return 1;
//       }
//       else{
//           int ans1=Integer.MAX_VALUE, ans2=Integer.MAX_VALUE, ans3=Integer.MAX_VALUE;
//           if(n-1>=0)
//               ans1=1+minsteps(n-1,x,y);
//           if(n-x>=0)
//               ans2=1+minsteps(n-x,x,y);
//           if(n-y>=0)
//               ans3=1+minsteps(n-y,x,y);
//            return Math.min(ans1,Math.min(ans2,ans3));
//       }
//      
//   }
    static int minsteps(int n,int x,int y){
       dp[0]=0;
       
           dp[1]=1;
           dp[x]=1;
           dp[y]=1;
     
      
      for(int i=2;i<=n;i++){
          if(i==1||i==x||i==y){
              continue;
          }
          else{
           int ans1=Integer.MAX_VALUE, ans2=Integer.MAX_VALUE, ans3=Integer.MAX_VALUE;
           if(i-1>=0)
               ans1=1+dp[i-1];
           if(i-x>=0)
               ans2=1+dp[(i-x)];
           if(i-y>=0)
               ans3=1+dp[i-y];
            dp[i]=Math.min(ans1,Math.min(ans2,ans3));
       }
      }
      return dp[n];
      
   }
    
}
