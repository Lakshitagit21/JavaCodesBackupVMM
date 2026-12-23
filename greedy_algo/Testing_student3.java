
package greedy_algo;

import java.util.*;

public class Testing_student3 
{
    public static void main(String[] args)
    {
        ArrayList<Student3> al = new ArrayList<>();
        
        al.add(new Student3(11, "mno", 90));
        al.add(new Student3(5,  "pqr", 92));
        al.add(new Student3(7,  "xyz", 98));
        
        //Collections.sort(al ,  new MyComparator() );
        
        Collections.sort(al,  (Student3 o1, Student3 o2) -> {return o1.rollno - o2.rollno;} );
        
        System.out.println(al);
    }
}
