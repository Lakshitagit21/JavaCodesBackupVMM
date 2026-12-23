
package dp_level_2.unbounded;


public class knapsack_unbounded_head {
    public static void main(String[] args) {
         int wt[]={1,50};
         
        int val[]={1,30};
        int w=100;
        int n=wt.length;
        System.out.println(  knapSack(w,wt,val,n,""));
    }

    private static int knapSack(int w, int[] wt, int[] val, int n, String ans) {
        if(w==0){
            return 0;
        }
        else if(n==0){
            return 0;
        }
        else{
            int index=n-1;
            int ans1=0,ans2=0;
            
            if(w-wt[index]>=0){
                ans1= val[index]+knapSack(w-wt[index], wt, val, n, ans+val[index]);
            }
            ans2=knapSack(w, wt, val, n-1, ans);
            return Math.max(ans1,ans2);
        }
    }
    
    
}
