
package dp_level_2.unbounded;

public class knapsack_unbounded_tail {
    public static void main(String[] args) {
         int wt[]={1,50};
         
        int val[]={1,30};
        int w=100;
        int n=wt.length;
       knapSack(w,wt,val,n,"");
    }

    private static void knapSack(int w, int[] wt, int[] val, int n, String ans) {
        if(w==0)
            System.out.println(ans);
        else if(n==0){
            //do nothing
        }
        else{
            int index=n-1;
            if(w-wt[index]>=0){
                knapSack(w-wt[index], wt, val, n, ans+val[index]);
            }
            knapSack(w, wt, val, n-1, ans);
        }
    }
    
}
