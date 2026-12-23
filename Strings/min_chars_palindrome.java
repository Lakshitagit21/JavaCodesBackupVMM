
package Strings;
import java.util.*;


public class min_chars_palindrome {
    public static void main(String[] args) {
        String s="hellolleh";
        System.out.println("min chars = "+ count(s));
    }
    static int count(String s){
        int size;
        String sub;
        if(isPalindrome(s)){
            return 0;
        }
        else{
            
        for(size=1;size<=s.length()-1;size++){
           sub=s.substring(0,size);
           String rev= new StringBuffer(sub).reverse().toString();
           if(isPalindrome(s+rev)){
               break;
           }
           
            
        }
        return size;
        }
        
    }
    static boolean isPalindrome(String s){
        return new StringBuffer(s).reverse().toString().equals(s);
    }
    
}
