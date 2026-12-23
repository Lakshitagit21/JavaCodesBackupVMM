
package recursion_2_tree;
import java.util.*;

public class generate_balanced_brackets {
    public static void main(String[] args) {
        int n=2;
        
        System.out.println(generateParenthesis( n));
    }
    public static List<String> generateParenthesis(int n) {
        List<String> al=new ArrayList<>();
        gen(n,al);
        return al;
    }
    static void gen(int n,List<String>al){
        gen(n-1,n,"(",al);
    }
    static void gen(int open,int closed, String ans,List<String>al){
        if(open==0 && closed==0){
            al.add(ans);
            //System.out.println(al);
        }
        else{
            //open
            if(open>0){
            gen(open-1,closed,ans+"(",al);
            //closed
            }
            if(closed>open){
                gen(open,closed-1,ans+")",al);
            }
        }
    }
    
}
