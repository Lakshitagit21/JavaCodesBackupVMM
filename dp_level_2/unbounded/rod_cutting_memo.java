
package dp_level_2.unbounded;

import java.util.Arrays;


public class rod_cutting_memo {
    static int dp[][];
    public static void main(String[] args) {
        int L=8;
        int[] prices={1,5,8,9,10,17,17,20};
        int len[]=new int[L];
        for(int i=0;i<L;i++){
            len[i]=i+1;
        }
       int n=prices.length;
        dp=new int[L+1][n+1];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        System.out.println(cut(prices, L, L, len));
    }
    static int cut(int price[],int L,int n,int len[]){
        if(L==0) return dp[0][n]= 0;
        else if(n==0) return dp[L][0]= 0;
        else{
            if(dp[L][n]!=-1){
                return dp[L][n];
            }
            else{
                int index=n-1,ans1=0,ans2=0;
            if(L-len[index]>=0)
                ans1=price[index]+cut(price, L-len[index], n, len);
            
            ans2=cut(price, L, n-1, len);
            return dp[L][n]= Math.max(ans1, ans2);
            }
            
        }
    }
    
}
