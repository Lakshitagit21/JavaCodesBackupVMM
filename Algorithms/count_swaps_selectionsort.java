
package Algorithms;


public class count_swaps_selectionsort {

    public static void main(String[] args) {
        int a[]=new int[100000];
        fillrandom(a);
        long start=System.currentTimeMillis();
        System.out.println( "swaps in selection "+selection(a));
        long end=System.currentTimeMillis();
        System.out.println("time in seconds "+(end-start)/1000.00);
    }
    static void fillrandom(int a[]){
        for(int i=0;i<=a.length-1;i++){
            int L=1;
            int U=100000;
            a[i]=(int)(L+(U-L+1)*Math.random());
        }
    }
    
    static long selection(int a[]){
        int n=a.length;
        long count=0;
        int i,j,t,small,pos;
        for(i=0;i<=n-2;i++){
            small=a[i];
            pos=i;
            for(j=i+1;j<=n-1;j++){
                if(a[j]<small){
                    small=a[j];
                    pos=j;
                }
            }
            t=a[i];
            a[i]=a[pos];
            a[pos]=t;
          count++;            
        }
        return count;
    }
}

    

