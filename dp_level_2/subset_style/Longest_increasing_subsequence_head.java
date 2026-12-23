
package dp_level_2.subset_style;


public class Longest_increasing_subsequence_head {
    public static void main(String[] args) {
        int a[]={10,9,2,5,3,7,101,18};
        int n=a.length;
        System.out.println(LIS(a, n, n, ""));
    }
    static int LIS(int a[],int n,int prev_index,String ans){
        if(n==0){
            
            System.out.println(ans);
            return 0;
        }
        else{
            int index=n-1, ans1=0,ans2=0;
            if(prev_index==a.length || (a[index]<a[prev_index])){
                ans1=1+LIS(a, n-1,index,a[index]+" "+ans);
            }
            ans2=LIS(a, n-1, prev_index, ans);
            return Math.max(ans1, ans2);
        }
    }
    
}
