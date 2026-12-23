
package LinkedList;


public class LLdemo {
    public static void main(String[] args) {
        Node start;
         
        Node nd1= new Node(10);
          Node nd2= new Node(20);
            Node nd3= new Node(30);
              Node nd4= new Node(40);
               
              
              start=nd1;
              nd1.next=nd2;
              nd2.next=nd3;
              nd3.next=nd4;
              nd4.next=null;
              
              System.out.println(nd1.val+"-->"+nd2.val+"-->"+nd3.val+"-->"+nd4.val+"-->"+"X");
              
              //traverse
              
              
              Node t=start;
              
              while(t!=null){
                  System.out.print(t.val+"-->");
                  t=t.next;
              }
              if(t==null)
                  System.out.print("X");
        
    }
    
}
