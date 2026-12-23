/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

import java.util.StringTokenizer;

/**
 *
 * @author lakshitasodhi
 */
public class Palindrome_partitioning_string_subset {

    public static void main(String[] args) {
        subset("aab", "", 0);
    }

    static void subset(String s, String ans, int i) {
        if (i == s.length()) {
            //System.out.println(ans);
            StringTokenizer st = new StringTokenizer(ans);
            int j, n = st.countTokens();
            boolean final_ans = true;
            for (j = 0; j < n; j++) {
                String p = st.nextToken();
                final_ans = final_ans & isPalin(p);
            }
            if (final_ans == true) {
                System.out.println(ans);
            }

        } // taki ek hi branch bane
        else if (i == s.length() - 1) {
            char ch = s.charAt(i);
            subset(s, ans + ch, i + 1);
        } else {
            char ch = s.charAt(i);
            //choose
            subset(s, ans + ch + " ", i + 1);
            //not choose
            subset(s, ans + ch, i + 1);
            //SUBSET OF STRING AUR ISSMEI FARAK YEH HAI KI ISSMEI HUM ANS+CH KAR RAHE HAI
        }
    }

    static boolean isPalin(String s) {
        StringBuffer sb = new StringBuffer(s);
        sb.reverse();

        if (s.equals(sb.toString())) {
            return true;
        } else {
            return false;
        }

    }

}
