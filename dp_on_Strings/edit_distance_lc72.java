
package dp_on_Strings;


public class edit_distance_lc72 {
    public static void main(String[] args) {
       String word1 = "horse", word2 = "ros";
        System.out.println(minDistance(word1, word2));
    }
   
    public static int minDistance(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        return edit(word1,word2,m,n);
    }
    static int edit(String s1,String s2,int m,int n){
        if(m==0)
        return n;
        else if(n==0)
        return m;
        else{
            int index1=m-1,index2=n-1;
            if(s1.charAt(index1)==s2.charAt(index2))
            return 0+edit(s1,s2,m-1,n-1);
            else{
                int del=1+edit(s1,s2,m-1,n);
                  int up=1+edit(s1,s2,m-1,n-1);
                  int ins=1+edit(s1,s2,m,n-1);
                  return Math.min(del,Math.min(up,ins));
            }

        }
    }
}
