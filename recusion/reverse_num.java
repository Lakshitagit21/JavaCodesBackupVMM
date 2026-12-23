
package recusion;
import java.util.*;

public class reverse_num {
    public static void main(String[] args) {
       revLoop(123); 
       rev(1234,0);
       int n=1234;
       String s=Integer.toString(n);
       int l=s.length();
       int ans =revH(123,l-1);
        System.out.println("ans="+ans);
    }
    static void revLoop(int n){
        int ans=0;
        int d;
        while(n>0){
        d=n%10;
        ans=ans*10+d;
        n=n/10;
        }
        System.out.println(ans);
    }
    static void rev(int n,int ans){
        if(n==0){
            System.out.println(ans);
        }
        else{
            int d=n%10;
            ans=ans*10+d;
            n=n/10;
            rev(n,ans);
        }
    }
    static int revH(int n,int i){
        if(n==0){
            return 0;
        }
        else{
              int r=n%10;
              n=n/10;
              return r*(int)Math.pow(10,i-1) + revH(n,i-1);
            
          
          
        }
    }
}
