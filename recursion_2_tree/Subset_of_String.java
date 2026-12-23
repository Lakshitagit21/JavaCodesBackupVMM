package recursion_2_tree;
//very imp
public class Subset_of_String {

    public static void main(String[] args) {
        subset("ABC", "", 0);
    }

    static void subset(String s, String ans, int i) {
        if (i == s.length()) {
            System.out.println(ans);
        } else {
            char ch = s.charAt(i);
            //choose
            subset(s, ans + ch, i + 1);
            //not choose
            subset(s, ans, i + 1);
        }
    }

}
