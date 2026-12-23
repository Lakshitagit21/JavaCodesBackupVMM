
package Strings;

import java.util.*;
public class sortString {
    public static void main(String[] args) {
        String s="hello";
        System.out.println(sort(s));
    }
    static String sort(String s){
        char a[]=s.toCharArray();
        Arrays.sort(a);
        String ans= new String(a);
        return ans;
    }
    
}
