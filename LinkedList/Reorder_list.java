package LinkedList;

public class Reorder_list {

    public static void main(String[] args) {

        MyLinkedList ll2 = new MyLinkedList();
        ll2.add(10);
        ll2.add(20);
        ll2.add(30);
        ll2.add(40);
        ll2.add(50);
        //ll2.add(60);

       Node start4= reorder(ll2.start);

       printList(start4);
    }

    static Node reorder(Node start) {
        int size = size(start);
        Node start2 = reverse(start);
         printList(start);
        printList(start2);
        Node start3 = null;
        Node t1 = start;
        Node t2 = start2;
int i=0;
       while(i<size){
            if (start3 == null) {
                //add as first
                Node nd = new Node(t1.val);
                start3 = nd;
                i++;
            } else{
                  
                add(start3, t1.val);
                i++;
                if(i==size){
                    break;
                }
            }
              
            t1=t1.next;

            add(start3, t2.val);
            i++;
             if(i==size){
                    break;
                }
        
            t2=t2.next;
            
        }
       //start= start3;
//        Node x = start;
//       Node y=start3;
//       while(y!=null){
//           x.val=y.val;
//           x=x.next;
//           y=y.next;
//           
//       }
//       printList(start);
return start3;
    }

    static void add(Node start, int val) {

        {
            Node t = start;
            while (t.next != null) {
                t = t.next;
            }
            Node nd = new Node(val);
            t.next = nd;
        }
    }

    static int size(Node start) {
        Node t = start;
        int i = 0;
        while (t != null) {
            i++;
            t = t.next;
        }
        return i;
    }

    static Node reverse(Node start) {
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
