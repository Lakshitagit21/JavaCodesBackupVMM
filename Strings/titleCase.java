package Strings;

import java.util.*;

public class titleCase {
    public static void main(String[] args) {
        
    
     Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s= sc.nextLine();
        StringTokenizer st=new StringTokenizer(s);
        int n= st.countTokens(); 
        String ans="";
         for(int i=0;i<n;i++){
           String p= st.nextToken();
          p= p.toLowerCase();
         char ch= p.charAt(0);
         ch=Character.toUpperCase(ch);
         p=ch+p.substring(1,p.length() );
         ans=ans+" "+p;
        
         }
         System.out.println(ans);
        
    }
    
   
    
}
