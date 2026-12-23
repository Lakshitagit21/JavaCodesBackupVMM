
package Algorithms;

import java.util.Arrays;

public class Merge_sort {
    public static void main(String[] args) {
        int a[]={80,70,60,50,40,30,20,10};
        int L=0;
        int U=a.length-1;
         System.out.println(Arrays.toString(a));
     divide(a,L,U);
     
       System.out.println("-- After Sorting --");
        System.out.println(Arrays.toString(a));

    }
    
    static void divide(int a[],int L,int U){
        
        
        if(L==U){
            return ;
        }
        else{
        int mid=(L+U)/2;
        
        divide(a,L,mid);
        divide(a,mid+1,U);
        splitandmergeback(a,L,U);
        
        }
        
    }
    
    static void splitandmergeback(int a[],int L,int U){
        //split logic
        
        int mid=(L+U)/2;
        
        int t1[]=new int[(mid-L+1)];
        int t2[]=new int[U-mid];
        
        for(int i=0;i<t1.length;i++){
            t1[i]=a[i+L];
        }
        for(int j=0;j<t2.length;j++){
            t2[j]=a[j+(mid+1)];
        }
        //System.out.println(Arrays.toString(t1));
         // System.out.println(Arrays.toString(t2));
          
          //merge back
          
          int m=t1.length;
          int n=t2.length;
          
          int i,j,k;
          i=0;
          j=0;
          //point from where part of Array start
          k=L;
          
          while(true){
              if(t1[i]<t2[j]){
                  a[k++]=t1[i++];
                  if(i==m){
                      //copy remaining
                      for(j=j;j<=n-1;j++){
                          a[k++]=t2[j];
                      }
                      break;
                  }
              }else{
                  a[k++]=t2[j++];
                  if(j==n){
                      //copy remaining
                      for(i=i;i<=m-1;i++){
                          a[k++]=t1[i];
                      }
                      break;
                  }
              }
          }
        //System.out.println(Arrays.toString(a));
    }
    
}
