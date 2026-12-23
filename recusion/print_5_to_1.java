
package recusion;


public class print_5_to_1 {
    public static void main(String[] args) {
        print(5);
    }
    static void print(int n){
        if(n==0){
            System.out.println("X");
        }
        else{
            System.out.println(n);
            print(n-1);
        }
    }
    
}
