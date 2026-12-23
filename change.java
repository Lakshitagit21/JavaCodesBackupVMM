
import java.util.Scanner;



public class change {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
            
        }
        System.out.println(lemonadeChange(a));
    }
     public static boolean lemonadeChange(int[] a) {
        int sum = 0;
        int c30 = 0, c60 = 0, c120 = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 30) {
                // do nothing
                c30++;
            } else if (a[i] == 60) {
                if (c30 > 0) {
                    c30--;
                } else {
                    return false;
                }
                c60++;
            }
            else if(a[i]==120){
                if (c60>0 && c30>0) {
                    c60--;
                    c30--;
                }
               else if(c30>=3 ){
                c30=c30-3;
                    
                }
                else{
                    return false;
                }
                c120++;
            }
        }
        return true;
    }
    
}
