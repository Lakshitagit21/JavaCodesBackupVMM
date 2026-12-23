
package LinkedList;


public class reverse_without_newLL {
    public static void main(String[] args) {
        
    
      MyLinkedList ll= new MyLinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(30);
         printList(ll.start);
       Node rev= reverse(ll.start);
        printList(rev);
    }
   static Node reverse(Node start){
       if(start==null||start.next==null){
           return start;
       }
       else{
           Node t1=null;
           Node t2=start;
           Node t3=start.next;
           
           while(true){
               t2.next=t1;
               t1=t2;
               t2=t3;
               if(t2==null){
                   break;
               }
               t3=t3.next;
           }
           start=t1;
           
       }
         return start;
        
    }
    static void printList(Node start){
        
        System.out.print("start --> ");
        
        Node t=start;
        while(t!=null){
            System.out.print(t.val+" --> ");
           t= t.next;
        }
        System.out.println("X");
    }
    
    
}
