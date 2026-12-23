
package Matrix;

import java.util.*;


public class SortRow {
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
          sortrow(n,a);
          System.out.println("after sorting row");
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
     static void sortrow(int n , int a[][]){
         for(int i=0;i<n;i++){
             Arrays.sort(a[i]);
         }
    
}
}
