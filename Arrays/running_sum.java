
package Arrays;

import java.util.Arrays;

public class running_sum {
    public static void main(String[] args) {
        int a[]={1,2,3,4};
        
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
            a[i]=sum;
        }
        System.out.println(Arrays.toString(a));
    }
 
}
