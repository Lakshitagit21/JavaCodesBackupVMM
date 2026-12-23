
import java.util.Scanner;


public class q4_tcs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        if(n<=0 || n>10000)
            System.out.println("Wrong input");
        else{
            calc(n);
        }
        
    }
    static void calc(int n){
        double area=n*n;
        double paint=area/2;
        double k= (double)2/3;
        double red_paint = paint * k;
        
        String ans=Double.toString(red_paint);
       
       ans=ans+0+0+0;
       int index=ans.indexOf(".");
       String newans=ans.substring(0,index)+ans.substring(index,index+3);
        System.out.println(newans);
       
    }
    
}
