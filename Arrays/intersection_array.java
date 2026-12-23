package Arrays;
import java.util.*;


public class intersection_array {
    public static void main(String[] args) {//lc-349
        int a[]={1,2,3,4,5};
        int b[]={5,6,2,3,9,2,3,5};
        int d[]=inter(a,b);
        System.out.println(Arrays.toString(d));
    }
    static int[] inter(int a[],int b[]){
        Set<Integer> hs=new HashSet<>();
        Set<Integer> hs1=new HashSet<>();
        int m = a.length;
        int n = b.length;
        for(int i=0;i<m;i++){
            hs.add(a[i]);
        }
         for(int i=0;i<n;i++){
           if(hs.contains(b[i])){
               hs1.add(b[i]);
           } 
        }
        int c[]=new int[hs1.size()];
        int i=0;
        for(int p:hs1){
            c[i]=p;
            i++;
        }
        return c;
    }
    }
    

