
package Matrix;

import java.util.*;


public class Columnsort {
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
          sortcol(n,a);
          System.out.println("after sorting columns");
          display(n,a);
    }
     static void display(int n,int a[][]){
          for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 System.out.print( a[i][j]);
             }
              System.out.println();
         }
     }
     static void sortcol(int n , int a[][]){
         int rows=a.length, cols= a[0].length;
         int b[]=new int[rows];
          for(int j=0;j<cols;j++){
         //move elements to b 
         for(int i=0;i<rows;i++){
             b[i]=a[i][j];
         }
             //sort
             Arrays.sort(b);
             //put back
              for(int i=0;i<rows;i++){
             a[i][j]=b[i];
         }
         }
     }
     }


