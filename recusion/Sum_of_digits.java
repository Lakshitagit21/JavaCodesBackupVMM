
package recusion;


public class Sum_of_digits {
    public static void main(String[] args) {
        sumT(1234,0);
        int ans=sumH(1234);
        System.out.println(ans);
    }
   static void sumT(int n,int sum){
        if(n==0)
            System.out.println(sum);
        else{
            int d=n%10;
            sum=sum+d;
            sumT(n/10,sum);
            
        }
        
    }
    static int sumH(int n){
        if(n==0)
           return 0;
        else{
            int d=n%10;
           
            sumH(n/10);
           return d+sumH(n/10); 
        }
        
    }
}
