
package Strings;

import java.util.*;
public class count_anagrams_in_String {
    public static void main(String[] args) {
         String s="ABCHELLOCABWORLDBAC";
         String w="ABC";
         count(s,w);
    }
    
    static void count(String s,String w){
       int c=0;
       int k=w.length();
        for(int i=0;i<=s.length()-k;i++){
            String sub=s.substring(i,i+k);
            //System.out.println(sub);
            if(isanagram(sub,w)){
                c++;
            }
        }
        System.out.println(c);
        
       
    }
    static boolean isanagram(String s1,String s2){
        char a[]=s1.toCharArray();
        char b[]=s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}
