
package LinkedList;


public class Delete_K_End {
    public static void main(String[] args) {
          MyLinkedList ll= new MyLinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(30);
         printList(ll.start);
         System.out.println(size(ll.start));
         int k=4;
         if(k==3){
            ll.start=ll.start.next;
           // printList(ll.start);
        }
         else{
      deleteK(ll.start,k);
         }
      printList(ll.start);
         
    }
    static void deleteK(Node start, int k){
        int index=size(start)-k;
//        if(index==0){
//            start=start.next;
//        }
//        else{
            deleteAt(start,index);
        //}
       // return start;
        
    }
   static void deleteAt(Node start,int index){
      {
            Node t=start;
            int i=0;
            while(t!=null){
                if(i==index-1)
                {
                    t.next=t.next.next;
                    break;
                }
                t=t.next;
                i++;
            }
        }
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
