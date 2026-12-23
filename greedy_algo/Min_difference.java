
package greedy_algo;

import java.util.Arrays;

public class Min_difference {
    public static void main(String[] args) {
        int a[]={7,5,8,4,1,6,3};
        System.out.println(mindiff(a));
    }
     static int mindiff(int a[]){
         int min=Integer.MAX_VALUE;
         Arrays.sort(a);
         for(int i=1;i<a.length;i++){
             int diff=a[i]-a[i-1];
             if(diff<min){
                 min=diff;
             }
         }
         return min;
     }
    
}
