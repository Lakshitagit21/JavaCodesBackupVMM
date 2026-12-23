
public class Filter_primes {
    public static void main(String[] args) {
        int n=100;
        System.out.println("count = "+ primes(n));
    }
    
    static int primes(int n){
        int count=0;
        for(int i=1;i<=n;i++){
            if(isPrime(i)){
                System.out.println(i);
                count++;
            }
        }
        return count;
    }
    
    static boolean isPrime(int n){
        if(n==1){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
           
        }
         return true;
    }
}
