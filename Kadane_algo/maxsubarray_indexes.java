
package Kadane_algo;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class maxsubarray_indexes {
    public static void main(String[] args) {
       
        int a[]={2,5,6,-15,8};
        System.out.println(Arrays.toString(maxSubArray(a)));
    }
     public static int[] maxSubArray(int[] nums) {
         int s=0,max_start=-1,max_end=-1;
        int sum=0,max=Integer.MIN_VALUE;
        
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

            if(sum>max){
                max=sum;
                max_start=s;
                max_end=i;
            }
            if(sum<0){
                 sum=0;
                 s=i+1;
            }
           
        }
         System.out.println("max_start: "+max_start);
         System.out.println("max_end: "+ max_end);
         int b[]=Arrays.copyOfRange(nums, max_start,max_end+1);
         
       return b;
    }
}
