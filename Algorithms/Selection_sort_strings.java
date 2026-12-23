/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algorithms;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class Selection_sort_strings {
     public static void main(String[] args) {
        String a[]={"arsh","avi","laksh","kartika","dhanu","gulu"};
        Selection(a);
        System.out.println("after sort");
        System.out.println(Arrays.toString(a));
    }
     static void Selection(String a[]){
         int i,j,pos,n=a.length;
         String t,small;
         for(i=0;i<=n-2;i++){
             //set small and pos as first ele
             small=a[i];
             pos=i;
             //find small
             for(j=i+1;j<=n-1;j++){
                 if(a[j].compareTo(small)<0){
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
    

