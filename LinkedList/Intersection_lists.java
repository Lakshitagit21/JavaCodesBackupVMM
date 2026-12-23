
package LinkedList;

import java.util.LinkedHashSet;


public class Intersection_lists {
     public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
         MyLinkedList ll2= new MyLinkedList();
          ll2.add(40);
        ll2.add(10);
        ll2.add(20);
     ll2.add(50);
        ll.add(20);
        ll.add(30);
        ll.add(40);
         ll.printList(ll.start);
         ll.printList(ll2.start);
        ll.printList(intersect(ll.start,ll2.start));
    }
     static Node intersect(Node start1,Node start2){
         LinkedHashSet<Integer> hs=new LinkedHashSet<>();
          LinkedHashSet<Integer> hs2=new LinkedHashSet<>();
         Node t1=start1;
         while(t1!=null){
             hs.add(t1.val);
             t1=t1.next;
         }
        
         
         Node t3=start2;
       while(t3!=null){
             if(hs.contains(t3.val)){
                 hs2.add(t3.val);
             }
             t3=t3.next;
        }
          Node start3=null;
           
            for(int p: hs2){
                if(start3==null){   // add first
                    Node nd=new Node(p);
                    start3=nd;
                }
                else{    //add more
                    Node t4= start3;
                    while(t4.next!=null){
                        t4=t4.next;
                    }
                    Node nd=new Node(p);
                    t4.next=nd;
                }
            }
            return start3;
         
         
     }
}
