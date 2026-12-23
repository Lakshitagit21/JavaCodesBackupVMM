import java.util.*;
public class dq_demo2 {
    public static void main(String[] args) {
        //double ended queue
        ArrayDeque<Integer> dq=new ArrayDeque<>();
        dq.addLast(10); 
        dq.addLast(20);
        dq.addLast(30);
        
        dq.addFirst(40);
        dq.addFirst(50);
        System.out.println(dq);
        
//        while(!dq.isEmpty()){
//            System.out.println(dq.removeFirst());
//        }
        
             while(!dq.isEmpty()){
            System.out.println(dq.removeLast());
        }
        
    }
    
    
}
