
package LinkedList;


public class MyLinkedList {
    
  public  Node start;
    
    boolean isEmpty(){
        if(start==null)
            return true;
        else
            return false;
    }
    
    
    void printList(Node start){
        
        System.out.print("start --> ");
        
        Node t=start;
        while(t!=null){
            System.out.print(t.val+" --> ");
           t= t.next;
        }
        System.out.println("X");
    }
    
    
   public void add(int val){
        
        if(isEmpty()){
            //add as first
            Node nd=new Node(val);
            start=nd;
        }
        else{
            Node t= start;
            while(t.next!=null){
                t=t.next;
            }
            Node nd=new Node(val);
            t.next=nd;
        }
    }
    
    int indexOf(int val){
        if(isEmpty()){
            return -1;
        }
        else{
            int i=0;
            Node t=start;
            while(t!=null){
                if(t.val==val){
                    return i;
                }
                else{
                    t=t.next;
                    i++;
                }
            }
            return -1;
        }
    }
    
    
    int size(){
        Node t=start;
        int i=0;
        while(t!=null){
            i++;
            t=t.next;
        }
        return i;
    }
    
    int getElementAt(int index){
        
        
        
        Node t=start;
         int l=size();
         if(index<0|| index>=l){
             return -1;
         }
         else{
             for(int i=0;i<=l-1;i++){
                 if(i==index){
                     return t.val;
                 }
                 else{
                     t=t.next;
                 }
             }
             return -1;
         }
        
    }
    
    void addFirst(int val){
        
        Node nd=new Node(val);
        nd.next=start;
        start=nd;
        
    }
    
    
    void update(int oldVal,int newVal){
        Node t=start;
        
        while(t!=null){
            if(t.val==oldVal){
                t.val=newVal;
                //break;
            }
           
                t=t.next;
        }
    }
    void deleteAt(int index){
        if(isEmpty() || index>=size()){
            //do nothing
        }
        else if(index==0){
            start=start.next;
        }
        else{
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
    
    void deleteVal(int val){
        if(isEmpty()){
            //do nothing
        }
        else{
            Node t=start;
            
            while(t.next!=null){
                //delete all vals
                if(t.val==val){
                    start=start.next;
                   break;
                }
                
                else if(t.next.val==val){
                    t.next=t.next.next;
                    break; //if only first val to be deleted
                }
                
                t=t.next;
                
            }
        }
    }
    
    int middleVal(Node start){
        int i=0;
        Node t=start;
        int l=size();
        int mid=l/2;
        while(t!=null){
            if(i==mid){
              return t.val;
            }
            
                t=t.next;
                i++;
        }
        return 0;
    }
    
    //return middle to end list
    Node middleNode(Node start){
        int l=size();
        
        if(l==1){
        return start;
        }
        else{
           
            Node t=start;
            int i=0;
            while(t!=null)
            {
                if(i==l/2){
                    break;
                }
                t=t.next;
                i++;
            }
            return t;
        }
    }
   
}
