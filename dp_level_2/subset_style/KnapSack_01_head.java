
package dp_level_2.subset_style;


public class KnapSack_01_head {
    public static void main(String[] args) {
        int wt[]={3,1,2,5,4};
        int val[]={10,90,30,70,40};
        int w=10;
        int n=wt.length;
        System.out.println(knapSack(w,wt,val,n));
    }
    static int knapSack(int w, int wt[], int val[] , int n){
        
        if(n==0 || w==0)
            return 0;
        else{
            int index=n-1;
            int ans1=0, ans2=0;
            if(w-wt[index]>=0)
                ans1=val[index]+knapSack(w-wt[index],wt,val,n-1);
            
            ans2=knapSack(w, wt, val, n-1);
             return Math.max(ans1,ans2);
        }
    }
}
