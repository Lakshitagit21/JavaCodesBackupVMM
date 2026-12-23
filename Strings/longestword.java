
package Strings;
import java.util.*;
public class longestword { 
    public static void main(String[] args) {
        
    
     Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s= sc.nextLine();
        StringTokenizer st=new StringTokenizer(s);
        int n= st.countTokens();
        String word="";
        int max=0;
        for(int i=0;i<n;i++){
           String p= st.nextToken();
           if(p.length()>max){
               word=p;
               max=p.length();
               
           }
    
}
        System.out.println(word+ " "+ max);
    }
}
    
