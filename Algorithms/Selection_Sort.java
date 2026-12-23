
package Algorithms;

import java.util.Arrays;

public class Selection_Sort {
     public static void main(String[] args) {
        int a[]={3,9,6,10,8,1,5,2,4,7};
        Selection(a);
        System.out.println("after sort");
        System.out.println(Arrays.toString(a));
    }
     static void Selection(int a[]){
         int i,j,t,pos,small,n=a.length;
         
         for(i=0;i<=n-2;i++){
             //set small and pos as first ele
             small=a[i];
             pos=i;
             //find small
             for(j=i+1;j<=n-1;j++){
                 if(a[j]< small){
                     small=a[j];
                     pos=j;
                 }
             }
             //swap i and pos
            t=a[i];
            a[i]=a[pos];
            a[pos]=t;
            
         }
     }
}
