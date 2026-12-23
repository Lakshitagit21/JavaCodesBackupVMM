
package Strings;
import java.util.*;

public class panagram {
    public static void main(String[] args) {
        
    

     String  s1="the qwick brown # fox jumps over the lazy dog*";
       
        System.out.println(cpanagram(s1));
    }
    
   static Boolean cpanagram(String s1){
       HashSet<Character>hs=new  HashSet<>();
       for(int i=0;i<s1.length();i++){
           char ch=s1.charAt(i);
           if(Character.isLetter(ch))
           {
               hs.add(ch);
           }
}
       return(hs.size()==26);
       
   }
}
