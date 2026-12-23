
package recursion_2_tree;

import LinkedList.MyLinkedList;
import LinkedList.Node;


public class print_reverse_linkedList {
    public static void main(String[] args) {
        MyLinkedList ll= new MyLinkedList();
        ll.add(10);
         ll.add(20);
        ll.add(30);
        ll.add(40);
        print(ll.start);
    }
    static void print(Node t){
        if(t==null){
            //do nothing
        }
        else{
            int p=t.val;
            print(t.next);
            System.out.println(p);
        }
        
    }
}
