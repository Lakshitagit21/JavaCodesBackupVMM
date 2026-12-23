package Arrays;


import java.util.Arrays;


public class mergearrays {
     public static void main(String[] args) {
     int a[]={1,2,3,4,5};
        int b[]={5,6,2,3,9};
        int d[]=merge(a,b);
        System.out.println(Arrays.toString(d));
    }
    static int[] merge(int a[],int b[]){
     int m = a.length;
        int n = b.length;
        
        int c[] = new int[m+n];
        
        // copy from first array
        for(int i=0; i<m; i++)
        {
            c[i] = a[i];
        }
        
        // copy from 2nd array, add offset
        for(int i=0; i<n; i++)
        {
            c[i+m] = b[i];
        }
        
        return c;

}
}