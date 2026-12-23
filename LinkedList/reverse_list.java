
package LinkedList;


public class reverse_list {
    public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(30);
         printList(ll.start);
        reverse(ll.start);
        printList(reverse(ll.start));
    }
   static Node reverse(Node start){
        Node start2=null;
        
        Node t=start;
        while(t!=null){
            Node nd=new Node(t.val);
            nd.next=start2;
            start2=nd;
            t=t.next; // addfirst ..element lo usske aage add kardo
        }
        return start2;
        
        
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
