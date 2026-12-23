
package Algorithms;


public class Count_swaps_insertionsort {
    


    public static void main(String[] args) {
        int a[]=new int[100000];
        fillrandom(a);
        long start=System.currentTimeMillis();
        System.out.println( "swaps in insertion "+insertion(a));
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
    
    static long insertion(int a[]){
        int i,j,t,l=a.length;
        long count=0;
        for(i=1;i<=l-1;i++){
            t=a[i];
            for(j=i-1;j>=0;j--){
                if(a[j]>t){
                    a[j+1]=a[j];
                    count++;
                }
                else{
                    break;
                }
            }
            a[j+1]=t;
            count++;
        }
       return count;
    }
}

    


    

