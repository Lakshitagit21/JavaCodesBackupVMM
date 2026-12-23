

package greedy_algo;


public class Student implements Comparable<Student>{
    int rollno;
    String name;
    int marks;

    public Student(int rollno, String name, int marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "("+rollno+", "+name+", "+marks+")";
    }

    @Override
    public int compareTo(Student o) {
        
        if(this.marks>o.marks)
            return 1;
        else if(this.marks<o.marks)
            return -1;
        else
            return 0;
    }

    @Override
    public boolean equals(Object obj) {
        Student o=(Student) obj;
        
        if(this.rollno==o.rollno && this.name.equals(o.name) && this.marks==o.marks)
            return true;
        else
            return false;
    }
    
        
    
    
}
