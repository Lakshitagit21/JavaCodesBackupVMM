/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

/**
 *
 * @author lakshitasodhi
 */
public class student2 implements Comparable<student2> {
   
    int rollno;
    String name;
    int marks;

    public student2(int rollno, String name, int marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

  

    @Override
    public String toString() {
        return "("+rollno+", "+name+", "+marks+")";
    }

    @Override
    public int compareTo(student2 o) {
     return this.rollno-o.rollno;
    }
    
    
    
}
