package Arrays;

import java.util.*;
public class missing_sum {
    public static void main(String[] args) {
        int a[]={1,2,3,4,6,7,8,9,10};
        System.out.println(missing(a));
    }
    static int missing(int a[]){
        int n=a.length+1;
        int exsum= (n*(n+1))/2;
        int acsum=Arrays.stream(a).sum();
        int diff=exsum-acsum;
        return diff;
        
    }
}
