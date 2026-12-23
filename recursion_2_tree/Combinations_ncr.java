
package recursion_2_tree;

public class Combinations_ncr {
    public static void main(String[] args) {
        int ans=comb(4,2);
        System.out.println(ans);
    }
   static int comb(int n,int r){
        if(r==0 ||r==n){
        return 1;
        
    }
        else
            return comb(n-1,r-1)+comb(n-1,r);
    }
}
