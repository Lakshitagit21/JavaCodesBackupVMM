package Strings;
import java.util.*;
public class sortstrings {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter String");
        String s= sc.nextLine();
        String a[]=s.split(" ");
        String ans="";
        Arrays.sort(a);
       for(int i=0;i<a.length;i++){
           ans=ans+" "+a[i];
       }
        System.out.println(ans);
    }
    
}
