
package Algorithms;

import java.util.Arrays;


public class quick_sort {
    public static void main(String[] args) {
     int a[]= {7,6,2,10,8,4,1,3,9,5};
     quicksort(a,0,a.length-1);
        System.out.println(Arrays.toString(a));
     
    }
    static void quicksort(int a[],int L,int U){
        if(L<U){
            int pos=partition(a,L,U);
            quicksort(a,L,pos-1);
            quicksort(a,pos+1,U);
        }
    }
    static int partition(int a[],int L,int U){
        int i=L-1,j,t,pivot=a[U];
        
        for(j=L;j<=U-1;j++){
            if(a[j]<pivot){
                i++;
                
                t=a[i];
                a[i]=a[j];
                a[j]=t;
            }
        }
    t=a[i+1];
    a[i+1]=a[U];
    a[U]=t;
    return i+1;
}
    
}
