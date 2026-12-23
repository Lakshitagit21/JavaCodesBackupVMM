
package recursion_2_tree;

public class Number_partition {
    public static void main(String[] args) {
        int n=4;
        partition(n,"");
    }
    static void partition(int n,String ans){
        if(n==0){
            System.out.println(ans);
        }
        else{
            for(int i=n;i>=1;i--){
                partition(n-i,ans+i+" ");
            }
        }
        
    }
    
}
