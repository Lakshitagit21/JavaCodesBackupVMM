/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

//anomymous inner class
public class Student3 
{
   int rollno;
   String name;
   int marks;

   public Student3(int rollno, String name, int marks) 
   {
      this.rollno = rollno;
      this.name = name;
      this.marks = marks;
   }

   @Override
   public String toString() 
   {
       // return "string form of object of student class";    
   
       return "("+rollno+", "+name+", "+marks+")";
   }
   
}
