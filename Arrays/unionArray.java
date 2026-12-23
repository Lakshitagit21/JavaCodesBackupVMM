package Arrays;


import java.util.*;


public class unionArray {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        int b[]={5,6,2,3,9};
        int d[]=union(a,b);
        System.out.println(Arrays.toString(d));
    }
    static int[] union(int a[],int b[]){
        LinkedHashSet<Integer> hs = new LinkedHashSet<>();
        
        for(int i=0;i<a.length;i++)
        {
            hs.add(a[i]);
        }
        
        for(int i=0;i<b.length;i++)
        {
            hs.add(b[i]);
        }
        
        //System.out.println(hs);
        
        int c[] = new int[hs.size()];
        
        int i=0;
        
        for(int p: hs)
        {
            c[i] = p;
            i++;    
        }
        
        
        return c;
    }
    }

