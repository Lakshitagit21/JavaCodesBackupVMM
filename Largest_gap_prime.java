
public class Largest_gap_prime {
    public static void main(String[] args) {
        int m=1;
        int n=100;
        System.out.println(longest(m,n));
    }
    static int longest(int L,int U){
        int large=0;
        int n1=L;
        int n2,diff;
        while(n1<=U){
            n2=nextPrime(n1);
            diff=n2-n1;
            if(diff>large){
                large=diff;
            }
            n1=n2;
        }
        return large;
    }
    
    static int nextPrime(int n){
        for(int i=n+1;;i++){
            if(isPrime(i)){
                return i;
            }
        }
    }
    static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    return false;
                }
            }
           return true; 
        }
       
    }
    
}
