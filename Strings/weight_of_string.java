package Strings;

import java.util.*;

public class weight_of_string {

    public static void main(String[] args) {

        String s = "abc def ghi";
        s = s + " ";
        weight(s);

    }

    static void weight(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                int p = (int) ch - 96;
                sum = sum + p;

            }
            if (ch == ' ') {
                System.out.println(sum);
                sum = 0;
            } 

        }
    }
}
