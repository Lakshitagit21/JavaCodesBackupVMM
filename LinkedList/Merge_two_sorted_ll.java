
package LinkedList;


public class Merge_two_sorted_ll {
   
    public static void main(String[] args) 
    {
        MyLinkedList ll1 = new MyLinkedList();
        ll1.add(5);
        ll1.add(15);
        ll1.add(25);
        ll1.add(35);
        
       
        MyLinkedList ll2 = new MyLinkedList();
       ll2.add(10);
       ll2.add(20);
       ll2.add(30);
       ll2.add(40);
       ll2.add(50);
       ll2.add(60);
       
        
        Node start3 = mergeTwoLists(ll1.start, ll2.start);
        
        printList(start3);
    }
    
    public static Node mergeTwoLists(Node start1, Node start2) 
    {
        
        Node t1 = start1;
        Node t2 = start2;
        
        Node start3 = null;
        
        
        if(start1==null && start2==null)
        {
            return null;
        }
        else if(start1!=null && start2==null)
        {
            return start1;
        }
        else if(start1==null && start2!=null)
        {
            return start2;
        }
        else
        {
        
        
        Node t3 = null;
        
        while(true)
        {
            if(t1.val<t2.val)
            {
                Node nd = new Node(t1.val);
                
                if(start3 == null)   // add first node
                {   
                    start3 = nd;
                    t3 = start3;
                }
                else                // add more, t3 is already at last node
                {
                    t3.next = nd;
                    t3 = t3.next;
                }
                
                t1 = t1.next;
                
                if(t1==null)
                {
                    // copy remaing from t2
                    while(t2!=null)
                    {
                        Node nd2 = new Node(t2.val);
                        
                        t3.next = nd2;
                        t3 = t3.next;
                        
                        t2 = t2.next;
                    }
                    
                    
                    break;
                }
            }
            else
            {
                Node nd = new Node(t2.val);
                
                if(start3 == null)   // add first node
                {   
                    start3 = nd;
                    t3 = start3;
                }
                else                // add more, t3 is already at last node
                {
                    t3.next = nd;
                    t3 = t3.next;
                }
                
                t2 = t2.next;
                
                if(t2==null)
                {
                    // copy remaing from t1
                    while(t1!=null)
                    {
                        Node nd2 = new Node(t1.val);
                        
                        t3.next = nd2;
                        t3 = t3.next;
                        
                        t1 = t1.next;
                    }
                    
                    break;
                }
            }
            
        }
        
        return start3;
      }
    }
    
     static void printList(Node start)
    {
        Node t = start;
        
        System.out.print("start -->");
        while(t!=null)
        {
            System.out.print(t.val+"-->");
            t = t.next;
        }
        System.out.println("X");
    }
}
    

