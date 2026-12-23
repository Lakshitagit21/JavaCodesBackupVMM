
package dp_level_2.subset_style;


public class Target_sum_head {
    public static void main(String[] args) {
        int a[]={1,2,7,8,10};
        int target=10;
        int n=a.length;
       int ans= ways(a, target, n, "");
        System.out.println(ans);
    }
    static int ways(int a[],int target,int n,String ans){
        if(target==0)
            return 1;
        else if(n==0)
           return 0;
        else{
            int ans1=0,ans2=0, index=n-1;
            if(target-a[index]>=0)
               ans1= ways(a, target-a[index], n-1, ans+ a[index]+" ");
            
           ans2= ways(a, target, n-1, ans);
           return (ans1+ans2);
        }
    }
         
}
