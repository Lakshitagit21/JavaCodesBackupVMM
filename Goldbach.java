
public class Goldbach {
    public static void main(String[] args) {
        goldbach(30);
    }
    static void goldbach(int n){
        for(int i=0;i<=n/2;i++){
            if(isPrime(i)&&isPrime(n-i)){
                System.out.println(i+" "+(n-i));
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
