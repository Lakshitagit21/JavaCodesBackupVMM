
package recusion;


public class Integer_to_Binary {
    public static void main(String[] args) {
        convertT(19,"");
        String ans=convertH(19);
        System.out.println(ans);
    }
    static void convertT(int n, String ans){
        if(n==0)
                System.out.println(ans);
        else{
            int r=n%2;
            ans=r+ans;
            convertT(n/2,ans);
        }
    }
    static String convertH(int n){
        if(n==0)
                return "";
        else{
            int r=n%2;
           
           return convertH(n/2)+r;
        }
    }
    //Integer.toBinaryString(n);
    
    
}
