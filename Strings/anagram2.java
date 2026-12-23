package Strings;
import java.util.*;
public class anagram2 {
    public static void main(String[] args) {
        String  s1="wolf";
       String  s2="flow";
        System.out.println(checkanagram(s1,s2));
    }
   static Boolean checkanagram(String s1,String s2){
       HashMap<Character,Integer>hm1=new  HashMap<>();
       for(int i=0;i<s1.length();i++){
           char ch=s1.charAt(i);
           if(hm1.get(ch)==null){
               hm1.put(ch, 1);
           }
           else{
               int val=hm1.get(ch);
               val=val+1;
               hm1.put(ch, val);
           }
           
       }
       
       HashMap<Character,Integer>hm2=new  HashMap<>();
       for(int i=0;i<s2.length();i++){
           char ch=s2.charAt(i);
           if(hm2.get(ch)==null){
               hm2.put(ch, 1);
           }
           else{
               int val=hm2.get(ch);
               val=val+1;
               hm2.put(ch, val);
           }
           
       }
       return(hm1.equals(hm2));
         
   }
    }
    

