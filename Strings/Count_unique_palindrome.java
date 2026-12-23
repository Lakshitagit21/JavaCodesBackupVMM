package Strings;

import java.util.*;

public class Count_unique_palindrome {
 static HashSet<String> hs=new HashSet<>();
    public static void main(String[] args) {
        String s = "ABCBADCBCB";
allsubs(s);
        System.out.println(hs);
    }
    
    
static void substring(String s,int k){
    //int count=0;
        for(int i=0;i<=s.length()-k;i++){
            String sub=s.substring(i,i+k);
           
            if(ispalindrome(sub)){
                 //System.out.println(sub);
                 hs.add(sub);
                //count++;
            }
        }
       // System.out.println("Count of size "+ k+ " "+ count);
    }
    static void allsubs(String s) {
        for (int i = 1; i <= s.length(); i++) {
            substring(s, i);
        }

    }

    static boolean ispalindrome(String s) {
        return new StringBuffer(s).reverse().toString().equals(s);
    }

}
