
import java.util.Scanner;


public class q1 {
    public static void main(String[] args) {
        
        System.out.println("enter no:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0 ||n>100){
            System.out.println("Wrong Input");
        }
        else
            calc(n);
    }
   static void calc(int n){
       String num=Integer.toBinaryString(n);
       String ans="";
       for(int i=0;i<num.length();i++){
           char ch=num.charAt(i);
           if(ch=='0')
               ans=ans+'1';
           else
               ans=ans+'0';
       }
       
       int val=0;
       int p=0;
       for(int i=ans.length()-1;i>=0;i--){
           int ch=ans.charAt(i)-'0';
           val=val+ ch*(int)Math.pow(2, p);
           p++;
           
       }
       System.out.println(val);
   }
    
}
