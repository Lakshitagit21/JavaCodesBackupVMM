
package dp_level_2.unbounded;


public class coin_change2_lc518_head {
    public static void main(String[] args) {
        int a[]={1,2,5};
        int amount=5;
        System.out.println(change(amount,a));
    }


    static int change(int amount, int[] coins) {
        return ways(coins,amount,coins.length);
    }
  static  int ways(int a[],int target,int n){
        if(target==0){
            return 1;
        }
        else if(n==0){
            return 0;
        }
        else{
            int index=n-1,ans1=0,ans2=0;
            if(target-a[index]>=0)
            ans1=ways(a,target-a[index],n);

            ans2=ways(a,target,n-1);
            return ans1+ans2;
        }
}
}
    

