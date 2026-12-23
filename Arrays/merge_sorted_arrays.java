
package Arrays;
import java.util.*;

public class merge_sorted_arrays {
    public static void main(String[] args) {
         int a[]={1,2,2,3,4,5,6,6};
        int b[]={6,6,7,7,7,8,9,9,11,11,11};
        int d[]=merge(a,b);
        System.out.println(Arrays.toString(d));
    }
    static int[] merge(int a[],int b[]){
         int m = a.length;
        int n = b.length;
        int i=0,j=0,k=0;
        int c[] = new int[m+n];
        while(i<m&&j<n){
            if(a[i]<=b[j]){
                c[k]=a[i];
                i++;
            }
            else{
                c[k]=b[j];
                j++;
            }
            k++;
        }
           
            if(i==m)
                {
                    while(j<n){
                     c[k]=b[j];
                j++;
                    k++;
            
        }
                }
           else if(j==n){
               while(i<m){
                c[k]=a[i];
                i++;
                k++;
            }
           }
        
        return c;
    }
    
}
