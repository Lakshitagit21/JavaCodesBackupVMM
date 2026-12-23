

import java.util.*;

/**
 *
 * @author lakshitasodhi
 */
public class stack1 {
    public static void main(String[] args) {
        Stack <Integer> st=new Stack<> ();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        System.out.println("size of stack "+ st.size());
         System.out.println("top element of stack "+ st.peek());
        System.out.println(st);
        while(! st.isEmpty()){
            System.out.println(st.pop());
        }
        //System.out.println(st.peek());
    }
}
