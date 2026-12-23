package recursion_2_tree;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class Subsets_in_lexographical_order {

    public static void main(String[] args) {
        String s = "ABC";
        System.out.println(subsets(s));
    }

    static List<String> subsets(String s) {
        TreeSet<String> main_list = new TreeSet<>();
        subsets(s, "", 0, main_list);
        List<String> al = new ArrayList<>();
        al.addAll(main_list);
        return al;

    }

    static void subsets(String s, String ans, int i, TreeSet<String> main_list) {
        if (i == s.length()) {
            System.out.println(ans);
            main_list.add(ans);
        } else {
            char ch = s.charAt(i);
            subsets(s, ans + ch, i + 1, main_list);
            subsets(s, ans, i + 1, main_list);

        }
    }

}
