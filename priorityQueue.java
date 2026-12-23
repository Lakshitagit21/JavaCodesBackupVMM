import java.util.*;
public class priorityQueue {
    
    
    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();//minheap
        pq.add(30);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(50);
         System.out.println(pq);
         while(!pq.isEmpty()){
             System.out.println(pq.remove());
         }
          
         
         
         PriorityQueue<Integer> pq1 =new PriorityQueue<>(Collections.reverseOrder());
          pq1.add(30);//maxheap
        pq1.add(20);
        pq1.add(40);
        pq1.add(10);
        pq1.add(50);
         System.out.println(pq1);
         while(!pq1.isEmpty()){
             System.out.println(pq1.remove());
         }
        
    }
    
}
