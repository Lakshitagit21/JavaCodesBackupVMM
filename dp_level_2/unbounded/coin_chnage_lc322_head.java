
package dp_level_2.unbounded;


public class coin_chnage_lc322_head {
    public static void main(String[] args) {
        int a[]={1,2,5};
        int amount=5;
        System.out.println(change(amount,a));
    }


    static int change(int amount, int[] coins) {
         int ans= ways(coins,amount,coins.length);
        if(ans==Integer.MAX_VALUE-1) return -1;
        else return ans;
       
    }
  static  int ways(int a[],int target,int n){
        if(target==0){
            return 0;
        }
        else if(n==0){
            return Integer.MAX_VALUE-1;
        }
        else{
            int index=n-1,ans1=Integer.MAX_VALUE-1,ans2=Integer.MAX_VALUE-1;
            if(target-a[index]>=0)
            ans1=1+ways(a,target-a[index],n);

            ans2=0+ways(a,target,n-1);
            return Math.min(ans1, ans2);
        }
}
}
    

