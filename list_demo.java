import java.util.*;
        
public class list_demo {
    public static void main(String[] args) {
         ArrayList<Integer> al = new ArrayList<>();
         
         al.add(10);
          al.add(20);
           al.add(30);
            al.add(40);
             al.add(50);
             
             System.out.println("element "+al.get(2));
             for(int i=0;i<al.size();i++){
                 System.out.println(al.get(i));
             }
             
             al.remove(1);
             System.out.println(al);
             
             for(int p:al){
                 System.out.println(p);
                 
             }
            
             al.set(3,200 );
             System.out.println(al);
             
             
             System.out.println("Linked list");
                     
             LinkedList<Integer> ll = new LinkedList<>();
         
         ll.add(10);
          ll.add(20);
           ll.add(30);
            ll.add(40);
             ll.add(50);
             
             System.out.println("element "+ll.get(2));
             for(int i=0;i<ll.size();i++){
                 System.out.println(ll.get(i));
             }
             
             ll.remove(1);
             System.out.println(ll);
             
             for(int p:ll){
                 System.out.println(p);
                 
             }
            
             ll.set(3,200 );
             System.out.println(ll);
                     
         
    }
   
    
    
}
