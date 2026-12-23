
package recusion;


public class CountDigits {
    public static void main(String[] args) {
        countT( 98760,0);
        int ans =countH(9876);
        System.out.println(ans);
    }
    static void countT(int n,int c){
        if(n==0)
            System.out.println(c);
        else{
            c++;
            countT(n/10,c);
        }
    }
    static int countH(int n){
        if(n==0)
            return 0;
        else
            return 1+countH(n/10);
    }
}
