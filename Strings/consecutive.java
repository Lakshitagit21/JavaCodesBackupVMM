package Strings;

public class consecutive {
     public static void main(String[] args) {

        String s = "abcc deeeeef ggghi ";
        s=s+" ";
        check(s);

    }
     
     static void check(String s){
         String ans="";
         for(int i=0;i<s.length()-1;i++){
             char ch=s.charAt(i);
             char ch1=s.charAt(i+1);
             if(ch!=ch1){
                 ans=ans+ch;
             }
//             if(ch==ch1){
//                 ans=ans;
//             }
         }
         System.out.println(ans);
       
         
     }
     
    
    
}
