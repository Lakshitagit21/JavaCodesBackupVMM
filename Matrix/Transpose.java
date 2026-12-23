
package Matrix;

import java.util.Scanner;


public class Transpose {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter value of n");
         int n =sc.nextInt();
         int a[][]=new int[n][n];
          System.out.println("Enter values");
         for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 a[i][j]=sc.nextInt();
             }
         }
          System.out.println("orginal");
          display(n,a);
        int b[][]=  trans2(n,a);
          System.out.println("after transpose");
          display(n,b);
          
        
    }
     static void display(int n,int a[][]){
          for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 System.out.print( a[i][j]);
             }
              System.out.println();
         }
     }
     static void trans(int n,int a[][]){
         int t;
         for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 if(i<j){
                     t=a[i][j];
                     a[i][j]=a[j][i];
                     a[j][i]=t;
                     
             }
             
         }
     }
     }
     static int[][] trans2(int n,int a[][]){
         int b[][]=new int [n][n];
         for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 
                     b[i][j]=a[j][i];
             }
             
         }
         return b;
     }
     }

