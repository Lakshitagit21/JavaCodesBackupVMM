
public class Twinprime {
    public static void main(String[] args) {
        TwinPrime(1,100);
    }
    static void TwinPrime(int m,int n){
        for(int i=m;i<=n;i++){
        if(isPrime(i)&& isPrime(i+2)){
            System.out.println(i+" "+ (i+2));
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
