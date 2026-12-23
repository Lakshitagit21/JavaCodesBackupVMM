
package Matrix;

import java.util.*;


public class ColumnSum {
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
          display(n,a);
        sum(n,a);
        sum2(n,a);
    }
    static void sum(int n,int a[][]){
         int sum;
         for(int i=0; i<n;i++){
             sum=0;
             for(int j=0;j<n;j++){
              
                   sum+=a[j][i];
             }
            System.out.println("sum = "+sum);    
         
     }
        
     } 
    static void sum2(int n,int a[][]){
         int sum;
         for(int j=0; j<n;j++){
             sum=0;
             for(int i=0; i<n;i++){
              
                   sum+=a[i][j];
             }
            System.out.println("sum = "+sum);    
         
     }
         
        
     }
    
    
    static void display(int n,int a[][]){
          for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 System.out.print( a[i][j]);
             }
              System.out.println();
         }
     }
}


