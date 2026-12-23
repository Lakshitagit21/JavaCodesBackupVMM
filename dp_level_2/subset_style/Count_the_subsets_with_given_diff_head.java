
package dp_level_2.subset_style;

import java.util.Arrays;


public class Count_the_subsets_with_given_diff_head {
    public static void main(String[] args) {
        int a[]={1,2,3,1,2};
        int k=1;
        int n=a.length;
        
        int sum=Arrays.stream(a).sum();
        int target1=(sum+k)/2;
        int target2=sum-target1;
         int ans= ways(a, target1, n, "");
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
