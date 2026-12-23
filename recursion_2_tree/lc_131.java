/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 *
 * @author lakshitasodhi
 */
public class lc_131 {

    public static void main(String[] args) {
        System.out.println( partition("aab"));
    }
 public static List<List<String>> partition(String s) {
     List<List<String>> main_list=new ArrayList<>();
     
     subset("aab", "", 0,main_list);
     return main_list;
        
    }
    static void subset(String s, String ans, int i,List<List<String>> main_list) {
        if (i == s.length()) {
            //System.out.println(ans);
            StringTokenizer st = new StringTokenizer(ans);
            int j, n = st.countTokens();
            List<String> list=new ArrayList<>();
            boolean final_ans = true;
            for (j = 0; j < n; j++) {
                String p = st.nextToken();
                list.add(p);
                final_ans = final_ans & isPalin(p);
            }
            if (final_ans == true) {
               // System.out.println(ans);
                main_list.add(list);
            }

        } // taki ek hi branch bane
        else if (i == s.length() - 1) {
            char ch = s.charAt(i);
            subset(s, ans + ch, i + 1,main_list);
        } else {
            char ch = s.charAt(i);
            //choose
            subset(s, ans + ch + " ", i + 1,main_list);
            //not choose
            subset(s, ans + ch, i + 1,main_list);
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
