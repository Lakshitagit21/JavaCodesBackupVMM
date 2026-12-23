
package recusion;


public class Power {
    public static void main(String[] args) {
        powerT(2,5,1);
        int ans=power(2,5);
        System.out.println("ans="+ans);
    }
    static void powerT(int x,int y,int ans){
        if(y==0){
            System.out.println(ans);
        }else{
            ans=x*ans;
            powerT(x,y-1,ans);
        }
    }
   static int power(int x,int y){
        if(y==0){
            return 1;
        }
        
            else{
            return x*power(x,y-1);
        }
        }
    
}
