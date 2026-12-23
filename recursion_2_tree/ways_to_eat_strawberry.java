
package recursion_2_tree;


public class ways_to_eat_strawberry {
    public static void main(String[] args) {
        ways(5,"");
    }
    static void ways(int n,String ans){
        if(n<0)
        {
            
        }
        else if(n==0){
            System.out.println(ans);
        }
        else{
            ways(n-1,ans+1+" ");
            ways(n-2,ans+2+" ");
        }
    }
    
}
