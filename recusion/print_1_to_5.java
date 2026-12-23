
package recusion;


public class print_1_to_5 {
    public static void main(String[] args) {
        print(5);
    }
    static void print(int n){
        if(n==0){
            System.out.println("X");
        }
        else{
           // System.out.println(n);
            print(n-1);
            System.out.println(n);
        }
    }
    
}
