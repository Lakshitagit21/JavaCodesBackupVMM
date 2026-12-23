
package recursion_2_tree;


public class Count_no_of_nodes_of_tree {
    public static void main(String[] args) {
        int count[]={0};
        fun(2,count);
        System.out.println(count[0]);
        int base[]={0};
        countBase(2,base);
        System.out.println("base cases = "+ base[0]);
    }
    static void fun(int n,int count[]){
        if(n==0){
            count[0]=count[0]+1;
        }
        else{
            count[0]=count[0]+1;
            fun(n-1,count);
            fun(n-1,count);
        }
    }
     static void countBase(int n,int count[]){
        if(n==0){
            count[0]=count[0]+1;
        }
        else{
           
            countBase(n-1,count);
            countBase(n-1,count);
        }
    }
}
