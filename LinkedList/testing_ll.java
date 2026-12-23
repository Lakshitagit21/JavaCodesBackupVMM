
package LinkedList;


public class testing_ll {
    public static void main(String[] args) {
        MyLinkedList ll= new MyLinkedList();
         MyLinkedList ll2= new MyLinkedList();
          ll2.add(20);
        ll2.add(30);
        ll2.add(40);
        System.out.println(ll.isEmpty());
        ll.add(20);
        ll.add(30);
        ll.add(40);
        ll.printList(ll.start);
        System.out.println( ll.indexOf(20));
         System.out.println(ll.indexOf(10));
        System.out.println( ll.indexOf(0));
        System.out.println("size "+ ll.size());
        System.out.println("getelemet at  "+ ll.getElementAt(9));
        ll.addFirst(60);
        ll.addFirst(70);
        ll.printList(ll.start);
        ll.update(70, 100);
        ll.printList(ll.start);
        System.out.println("new size "+ ll.size());
        ll.deleteAt(0);
        ll.printList(ll.start);
        
       // ll.deleteVal(30);
        ll.printList(ll.start);
        System.out.println(ll.middleVal(ll.start));
       // ll.middleNode(ll.start);
        ll.printList(ll.middleNode(ll.start));
     
       

    }
    
}
