
package Strings;


public class intPalin {
    public static void main(String[] args) {
        System.out.println( isPalindrome(100));
    }

  
    static public boolean isPalindrome(int x) {
        String s= Integer.toString(x);
        return new StringBuffer(s).reverse().toString().equals(s);
        
    }
    
}
