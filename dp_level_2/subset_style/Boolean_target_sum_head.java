
package dp_level_2.subset_style;


public class Boolean_target_sum_head {
    public static void main(String[] args) {
          int a[] = {1, 2, 7, 8, 10};
        int target = 10;
        int n = a.length;
     
       
        Boolean ans = ways(a, target, n);
        System.out.println(ans);
    }
    
     static Boolean ways(int a[], int target, int n){
        if(target==0)
            return true;
        else if(n==0)
        return false;
        else{
            int index=n-1;
            boolean ans1=false, ans2=false;
            if(target-a[index]>=0)
                ans1=ways(a,target-a[index],n-1);
            
            ans2=ways(a, target, n-1);
            
            return ans1 || ans2;
        }
    }
    
}
