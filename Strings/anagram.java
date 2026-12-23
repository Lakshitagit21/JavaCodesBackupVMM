
package Strings;
import java.util.*;

public class anagram {
    public static void main(String[] args) {
      String  s1="wolfs";
       String  s2="flow";
        System.out.println(checkanagram(s1,s2));
    }
   static Boolean checkanagram(String s1,String s2){
       char ch1[]= s1.toCharArray();
       char ch2[]= s2.toCharArray();
       Arrays.sort(ch1);
       Arrays.sort(ch2);
       return (Arrays.equals(ch1,ch2));
   }
    
}
