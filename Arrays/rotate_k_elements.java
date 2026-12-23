package Arrays;


import java.util.*;


public class rotate_k_elements {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50,60,70,80,90,100};
        int k=3;
       
        int c[]=rotate(a,k);
        System.out.println(Arrays.toString(c));
         int d[]=rotate1(a,k);
        System.out.println(Arrays.toString(d));
      
        
    }
    static int[] rotate(int a[],int k){
        int b[]=new int[a.length];
        int l=a.length-k;
        for(int i=l;i<a.length;i++){
            b[i-l]=a[i];
        }
         for(int i=k;i<a.length;i++){
             b[i]=a[i-k];
         }
         return b;
    }
    
    static int[] rotate1(int a[],int k){
        int e[]=Arrays.copyOfRange(a, a.length-k, a.length);
          for(int i=a.length-k-1;i>=0;i--){
              a[i+k]=a[i];
              
          }
           for(int i=0;i<e.length;i++){
               a[i]=e[i];
           }
           
          
          
         return a;
    }
    
}
