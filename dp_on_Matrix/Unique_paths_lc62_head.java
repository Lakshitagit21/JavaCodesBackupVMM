
package dp_on_Matrix;

public class Unique_paths_lc62_head {
    public static void main(String[] args) {
        int m=3;
        int n=3;
        System.out.println(paths(m-1,n-1));
    }
    static int paths(int m,int n){
        if(m==0 && n==0) return 1;
        else{
            int ans1=0,ans2=0;
            
            if(m>0)ans1=paths(m-1,n);
            
            if(n>0)ans2=paths(m,n-1);
            return ans1+ans2;
        }
    }
}
