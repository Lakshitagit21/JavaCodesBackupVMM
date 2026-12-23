
package Algorithms;

import java.util.Arrays;


public class Bubble_sort_strings {
    
 public static void main(String[] args) {
     String a[]={"arsh","avi","laksh","kartika","dhanu","gulu"};
        bubble(a);
        System.out.println("after sort");
        System.out.println(Arrays.toString(a));
    }
    static void bubble(String a[]){
        int i,j,n=a.length;
        String t;
        for(i=0;i<=n-2;i++){
            for(j=0;j<=n-2-i;j++){
                if(a[j].compareTo(a[j+1])>0){
                    t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                    
                }
            }
        }
    }
    
}

