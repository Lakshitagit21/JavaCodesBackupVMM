
package Strings;


public class sunstringKsize {
    public static void main(String[] args) {
        String s="helloworld";
        int k=3;
        substring(s,k);
        allSubstrings(s);
    }
    static void substring(String s,int k){
        for(int i=0;i<=s.length()-k;i++){
            String sub=s.substring(i,i+k);
            System.out.println(sub);
        }
    }
   static void allSubstrings(String s){
        for(int i=1;i<=s.length();i++){
            System.out.println("size = "+i);
            substring(s,i);
            System.out.println("------------------------------------");
            
        }
    }
}
