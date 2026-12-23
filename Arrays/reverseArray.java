package Arrays;


import java.util.*;
public class reverseArray {
    public static void main(String[] args) {
        int a[]={10,20,30,40,50,60,70,80,90,100};
        System.out.println(Arrays.toString(a));
        reverse(a);
        System.out.println(Arrays.toString(a));
        
        
        
    }
   static void reverse(int a[]){
      int l=a.length,t;
       
       for(int i=0;i<=(l/2)-1;i++){
           t=a[i];
           a[i]=a[l-1-i];
           a[l-1-i]=t;
       }
       
        
    }
}
