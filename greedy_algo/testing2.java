
package greedy_algo;

import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author lakshitasodhi
 */
public class testing2 {
    public static void main(String[] args) {
        ArrayList<student2> al=new ArrayList<>();
          al.add(new student2(32, "poi", 45));
        al.add(new student2(1, "abc", 90));
          al.add(new student2(2, "mno", 78));
          
          
          System.out.println(al);
          Collections.sort(al);
          System.out.println(al);
        
    }
}
