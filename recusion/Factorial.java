
package recusion;


public class Factorial {
     public static void main(String[] args) {
        factT(5,1);
        int ans = factH(5);
        System.out.println(ans);
    }
    static void factT(int n,int fact){
        if(n==1){
            System.out.println(fact);
        }
        else{
            fact=fact*n;
            factT(n-1,fact);
        }
    }
    static int factH(int n){
        
        //return (n==0) ? 0 :  n + calchead(n-1);
        if(n==1){
            return 1;
        }
        else{
           return n*factH(n-1);
        }
    }
    
    
}

