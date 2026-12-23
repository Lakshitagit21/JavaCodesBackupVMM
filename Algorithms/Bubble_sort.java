
package Algorithms;

import java.util.Arrays;

public class Bubble_sort {
    public static void main(String[] args) {
        int a[]={3,9,6,10,8,1,5,2,4,7};
        bubble(a);
        System.out.println("after sort");
        System.out.println(Arrays.toString(a));
    }
    static void bubble(int a[]){
        int i,j,t,n=a.length;
        for(i=0;i<=n-2;i++){
            for(j=0;j<=n-2-i;j++){
                if(a[j]>a[j+1]){
                    t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                    
                }
            }
        }
    }
    
}
