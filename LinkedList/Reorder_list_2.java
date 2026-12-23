
package LinkedList;

import java.util.ArrayDeque;

public class Reorder_list_2 {
     public static void main(String[] args) {

        MyLinkedList ll2 = new MyLinkedList();
        ll2.add(10);
        ll2.add(20);
        ll2.add(30);
        ll2.add(40);
        ll2.add(50);
        ll2.add(60);

       Node start4= reorder(ll2.start);

       printList(start4);
     }
     static Node reorder(Node start){
         Node t=start;
        
          ArrayDeque<Integer> dq = new ArrayDeque<>();
          while(t!=null){
              dq.add(t.val);
              t=t.next;
          }
          start=null;
          
          while(true){
              int val1=dq.removeFirst();
              //add to start2
              if(start==null){
                  Node nd=new Node(val1);
                  start=nd;
                  
              }else{
                  Node t2=start;
                 while(t2.next!=null){
                     t2=t2.next;
                     
                 }
                 Node nd=new Node(val1);
                 t2.next=nd;
              }
              if(dq.isEmpty()){
                  break;
              }
              int val2=dq.removeLast();
              
              //add to start2
                Node t2=start;
              while(t2.next!=null){
                     t2=t2.next;
                     
                }
                 Node nd=new Node(val2);
                 t2.next=nd;
               if(dq.isEmpty()){
                  break;
              }
              
              
          }
        return start;
     }
    static void printList(Node start) {
        Node t = start;

        System.out.print("start -->");
        while (t != null) {
            System.out.print(t.val + "-->");
            t = t.next;
        }
        System.out.println("X");
    }
}
