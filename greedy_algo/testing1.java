/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

/**
 *
 * @author lakshitasodhi
 */
public class testing1 {
    public static void main(String[] args) {
        
        Student st=new Student(1, "abc", 90);
        
         Student st2=new Student(2, "pqr", 80);
         System.out.println(st);
         System.out.println(st2);
         
         System.out.println(st.compareTo(st2));
         System.out.println("equals "+ st.equals(st2));
        
    }
    
}
