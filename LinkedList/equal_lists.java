
package LinkedList;


public class equal_lists {
    public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(30);
         MyLinkedList ll2= new MyLinkedList();
        
        ll2.add(10);
        ll2.add(20);
        ll2.add(30);
         printList(ll.start);
         
           printList(ll2.start);
         System.out.println(size(ll.start));
         System.out.println(equal(ll.start,ll2.start));
    }
    static boolean equal(Node start1,Node start2){
        int l1=size(start1);
        int l2=size(start2);
        if(l1!=l2){
            return false;
        }
        else {
            Node t=start1;
            Node t2=start2;
            while(t!=null){
                if(t.val!=t2.val){
                    return false;
                }
                t=t.next;
                t2=t2.next;
            }
        }
        return true;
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
      static int size(Node start)
     {
         int i=0;
      Node t=start;
      while(t!=null){
          t=t.next;
          i++;
      }
      return i;
     }
}
