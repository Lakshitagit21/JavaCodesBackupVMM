
package recursion_2_tree;


public class Generate_anagrams {
    public static void main(String[] args) {
        String s="ABC";
        combinations(s,"");
    }
    static void combinations(String s,String ans){
        if(s.equals("")){
            System.out.println(ans);
        }
        else{
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                String rem=s.substring(0,i)+s.substring(i+1);
                combinations(rem,ans+ch);
                
            }
        }
    }
    
}
