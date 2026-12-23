
package recusion;

import java.util.Stack;

public class print_elements_stack {
    public static void main(String[] args) {
         Stack <Integer> st=new Stack<> ();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
         System.out.println(st);
         print(st);
    }
    static void print( Stack<Integer> st){
        if(st.isEmpty()){
            //do nothing
        }
        else{
            int t=st.pop();
            print(st);
            System.out.println(t);
        }
    }
}
