
package Matrix;

import java.util.Scanner;

public class MirrorMatrix {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter value of m");
         int m =sc.nextInt();
          System.out.println("Enter value of n");
         int n =sc.nextInt();
         int a[][]=new int[m][n];
          System.out.println("Enter values");
         for(int i=0; i<m;i++){
             for(int j=0;j<n;j++){
                 a[i][j]=sc.nextInt();
             }
         }
          System.out.println("orginal");
          display(a);
          mirror(a);
           System.out.println("after mirror");
          display(a);
        
    }
     static void display(int a[][]){
         int m=a.length;
         int n=a[0].length;
          for(int i=0; i<m;i++){
             for(int j=0;j<n;j++){
                 System.out.print( a[i][j]);
             }
              System.out.println();
         }
     }
     static void mirror(int a[][]){
         int m=a.length, n=a[0].length,t;
         for(int i=0; i<m;i++){
             for(int j=0;j<=n/2;j++){
                t=a[i][j];
                a[i][j]=a[i][n-1-j];
                a[i][n-1-j]=t;
             }
         }
         
     }
}