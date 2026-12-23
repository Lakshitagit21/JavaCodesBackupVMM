package Matrix;

import java.util.*;


public class sumOfDiagonals {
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
         sum3(n,a);
    }
     static void display(int n,int a[][]){
          for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 System.out.print( a[i][j]);
             }
              System.out.println();
         }
     }
     static void sum(int n,int a[][]){
         int sum=0;
         for(int i=0; i<n;i++){
             
             for(int j=0;j<n;j++){
               if(i==j||i+j==n-1){
                   sum+=a[i][j];
             }
              
         }
     }
         System.out.println("sum = "+sum); 
     }
     static void sum2(int n,int a[][]){
         int sum=0;
         for(int i=0; i<n;i++){
             
             for(int j=0;j<n;j++){
               if(i==j){
                   sum+=a[i][j];
             }
               if(i+j==n-1){
                   sum+=a[i][j]; 
              
         }
     }
        
     }
          System.out.println("sum = "+sum); 
}
      static void sum3(int n,int a[][]){
         int sum=0;
         for(int i=0; i<n;i++){
             sum=sum+a[i][i];
             
             
         }
         for(int i=0; i<n;i++){
             sum=sum+a[i][n-1-i];
             
             
         }
          System.out.println("sum = "+sum); 
}
     

}

