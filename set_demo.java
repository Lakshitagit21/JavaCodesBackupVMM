import java.util.*;
public class set_demo {
    
    
    public static void main(String[] args) {
        HashSet<Integer> pq=new HashSet<>();// hash codes random order
        pq.add(30);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(50);
        pq.add(30);
        pq.add(20);
         System.out.println(" hashset"+pq);
         
         System.out.println(pq.size());
        
        TreeSet<Integer> pq1 =new TreeSet<>(Collections.reverseOrder());
          pq1.add(30);// ascending or descending
        pq1.add(20);
        pq1.add(40);
        pq1.add(10);
        pq1.add(50);
        pq1.add(20);
        pq1.add(40);
         System.out.println(pq1);
          System.out.println(pq1.size());
         
 TreeSet<Integer> pq2 =new TreeSet<>();
          pq2.add(30);// ascending or descending
        pq2.add(20);
        pq2.add(40);
        pq2.add(10);
        pq2.add(50);
        pq2.add(20);
        pq2.add(40);
         System.out.println(pq2);
          System.out.println(pq2.size());
         
          LinkedHashSet<Integer> pq3 =new LinkedHashSet<>();
          pq3.add(30);// same order
        pq3.add(20);
        pq3.add(40);
        pq3.add(10);
        pq3.add(50);
        pq3.add(20);
        pq3.add(40);
         System.out.println(pq3);
          System.out.println(pq3.size());
         
        
        
    }
    
}

