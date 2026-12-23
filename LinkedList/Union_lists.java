
package LinkedList;
import java.util.*;

public class Union_lists {
     public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
         MyLinkedList ll2= new MyLinkedList();
          ll2.add(10);
        ll2.add(10);
        ll2.add(20);
     ll2.add(50);
        ll.add(20);
        ll.add(30);
        ll.add(40);
         ll.printList(ll.start);
         ll.printList(ll2.start);
        ll.printList(union(ll.start,ll2.start));
    }
     static Node union(Node start1, Node start2){
         LinkedHashSet<Integer> hs=new LinkedHashSet<>();
         Node t1=start1;
         while(t1!=null){
             hs.add(t1.val);
             t1=t1.next;
         }
         Node t2=start2;  // add in hashset
         while(t2!=null){
             hs.add(t2.val);
             t2=t2.next;
         }
            Node start3=null;
           
            for(int p: hs){
                if(start3==null){   // add first
                    Node nd=new Node(p);
                    start3=nd;
                }
                else{    //add more
                    Node t3= start3;
                    while(t3.next!=null){
                        t3=t3.next;
                    }
                    Node nd=new Node(p);
                    t3.next=nd;
                }
            }
            return start3;
         
     }
    
}
