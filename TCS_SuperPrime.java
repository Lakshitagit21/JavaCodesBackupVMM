
public class TCS_SuperPrime {
    public static void main(String[] args) {
        System.out.println(SuperPrime(7));
    }
    static boolean SuperPrime(int n){
        if(isPrime(n)){
            
        
     
        int n1=0;
        int n2,sum=0;
        while(sum<=n){
            n2=nextPrime(n1);
             sum=sum+n2;
            if(sum==n){
               return true;
            }
         n1=n2;
        }
        return false;
    }
    return false;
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
