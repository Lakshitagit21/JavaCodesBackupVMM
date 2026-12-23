
package Strings;
import java.util.*;

//First in first out--> F.I.F.O
public class shortForm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s= sc.nextLine();
        StringTokenizer st=new StringTokenizer(s);
        int n= st.countTokens();
        String ans="";
        for(int i=0;i<n;i++){
           String p= st.nextToken();
           ans=ans+p.charAt(0)+".";
        }
        ans=ans.toUpperCase();
        System.out.println(ans);
    }
    
}
