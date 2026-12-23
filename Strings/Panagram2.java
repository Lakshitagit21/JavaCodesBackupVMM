
package Strings;
import java.util.*;
//print  missing words

public class Panagram2 {
    public static void main(String[] args) {
        
    

     String  s1="the qwick brown # fojumps ovr the azy dog*";
       
       cpanagram(s1);
    }
    
   static void cpanagram(String s1){
       HashSet<Character>hs=new  HashSet<>();
       for(int i=0;i<s1.length();i++){
           char ch=s1.charAt(i);
           if(Character.isLetter(ch))
           {
               hs.add(ch);
           }
}
       for(char ch='a';ch<='z';ch++){
           if(hs.contains(ch)){
               //do nothing
           }
           else{
               System.out.println(ch);
           }
           
       }
       
   }
}
