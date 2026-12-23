
package recursion_2_tree;


public class demo1 {
    public static void main(String[] args) {
        fun(3);
    }
    static void fun(int n){
        if(n==0)
            System.out.println("x");
        else{
            fun(n-1);
            System.out.println(n);
            fun(n-1);
        }
    }
}
