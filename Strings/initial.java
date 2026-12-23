
package Strings;
import java.util.*;

//First in first out--> F.I.F.O
public class initial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s= sc.nextLine();
        StringTokenizer st=new StringTokenizer(s);
        int n= st.countTokens();
        String ans="";
        for(int i=0;i<n-1;i++){
           String p= st.nextToken();
           ans=ans+p.charAt(0)+".";
        }
        
        ans=ans.toUpperCase();
        String last=st.nextToken();
        char ch=last.charAt(0);
        ch=Character.toUpperCase(ch);
        last= ch+ last.substring(1, last.length());
        ans=ans+last;
        System.out.println(ans);
    }
    
}
