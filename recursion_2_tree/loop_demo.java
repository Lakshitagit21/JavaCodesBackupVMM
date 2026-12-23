
package recursion_2_tree;


public class loop_demo {
    public static void main(String[] args) {
        fun(3);
    }
  static  void fun(int n){
        if(n<0)
            System.out.println("X");
        else if(n==0)
            System.out.println(0);
        else{
            System.out.println(n);
            for(int i=1;i<=3;i++){
                fun(n-i);
            }
        }
    }
}
