
package dp_level_2.subset_style;


public class Target_sum_tail {
    public static void main(String[] args) {
        int a[]={1,2,7,8,10};
        int target=10;
        int n=a.length;
        ways(a, target, n, "");
    }
    static void ways(int a[],int target,int n,String ans){
        if(target==0)
            System.out.println(ans);
        else if(n==0)
            System.out.println("X");
        else{
            int index=n-1;
            if(target-a[index]>=0)
                ways(a, target-a[index], n-1, ans+ a[index]+" ");
            
            ways(a, target, n-1, ans);
        }
    }
         
}
