package Arrays;

import java.util.*;
public class leetcode_217_containsDuplicate {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7};
        System.out.println(duplicate(a));
    }
    static boolean duplicate(int a[]){
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<a.length;i++){
            hs.add(a[i]);
        }
        if(hs.size()!=a.length){
            return true;
        }
        else 
            return false;
    }
}
