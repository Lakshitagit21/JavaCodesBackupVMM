
package LinkedList;

public class Palindrome_lists {
    public static void main(String[] args) {
         MyLinkedList ll= new MyLinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(20);
      
        
         printList(ll.start);
         
        
         System.out.println(size(ll.start));
         System.out.println(palin(ll.start));
    }
    static boolean palin(Node start){
        Node start2=reverse(start);
        return equal(start,start2);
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
