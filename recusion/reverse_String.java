
package recusion;


public class reverse_String {
    public static void main(String[] args) {
        String s="hello";
        int l=s.length();
        String ans= rev(s,l-1);
        System.out.println(ans);
       reverse("hello","",5-1);
    }
    static void reverse(String s,String rev,int i){
        if(i==-1){
            System.out.println(rev);
            
        }
        else{
            //int l=s.length();
            rev=rev+s.charAt(i);
            reverse(s,rev,i-1);
        }
     
        
    }
   static String rev(String s,int l){
       if(l==-1){
           return "";
                   
       }
       else{
           return s.charAt(l)+rev(s,l-1);
       }
   }
}
