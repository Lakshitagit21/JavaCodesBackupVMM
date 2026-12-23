
import java.math.*;

public class fact100 {
    public static void main(String[] args) {
        BigInteger ans= new BigInteger("1");
        
        int n=100;
   
    for(int i=n;i>=1;i--){
            ans=ans.multiply(BigInteger.valueOf(i));
        }
        System.out.println(ans);
        
        fact2();
    }
   static void fact2(){
      BigInteger n =new BigInteger("100");
       BigInteger fact =new BigInteger("1");
       BigInteger i;
       for(i=n;i.compareTo(BigInteger.ONE)>=1;i=i.subtract(BigInteger.ONE)){
           fact=fact.multiply(i);
       }
       System.out.println(fact);
    }
}
