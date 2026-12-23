/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;
import java.util.*;
public class MyComparator implements Comparator<Student3>
{
    @Override
    public int compare(Student3 o1, Student3 o2) 
    {
        return o1.rollno - o2.rollno;
    }   
}