
package LinkedList;


public class Merge_list {
    public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
         MyLinkedList ll2= new MyLinkedList();
          ll2.add(10);
        ll2.add(50);
        ll2.add(70);
     
        ll.add(20);
        ll.add(30);
        ll.add(40);
         ll.printList(ll.start);
         ll.printList(ll2.start);
        ll.printList(merge(ll.start,ll2.start));
    }
    static Node merge (Node start1,Node start2){
        Node t=start1;
        while(t.next!=null){
            t=t.next;
        }
        t.next=start2;
        return start1;
    }
    
}
