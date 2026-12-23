
package recusion;


public class sum_of_number {
    public static void main(String[] args) {
        calcTail(5,0);
        int ans = calchead(5);
        System.out.println(ans);
    }
    static void calcTail(int n,int sum){
        if(n==0){
            System.out.println(sum);
        }
        else{
            sum=sum+n;
            calcTail(n-1,sum);
        }
    }
    static int calchead(int n){
        
        //return (n==0) ? 0 :  n + calchead(n-1);
        if(n==0){
            return 0;
        }
        else{
           return n+calchead(n-1);
        }
    }
    
    
}
