
package recusion;


public class Smallest_digit {
    public static void main(String[] args) {
        int n=1223409;
        int min=n%10;
        smallT(n,min);
        int ans=smallH(n);
        System.out.println(ans);
    }
    static void smallT(int n,int min){
        if(n==0){
            System.out.println(min);
        }
        else{
           
            int d=n%10;
            if(min>d){
                min=d;
            }
            smallT(n/10,min);
        }
    }
    static int smallH(int n){
        if(n==0){
            return 10;
        }
        else{
            int d=n%10;
            int min= Math.min(d,smallH(n/10));// d store karke rakhlo..piche jaake smallest le ao firr dono mei se min return kardo
            return min;
        }
    }
    
}
