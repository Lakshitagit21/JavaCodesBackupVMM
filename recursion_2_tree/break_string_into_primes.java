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
public class break_string_into_primes {
    
 public static void main(String[] args) {
        subset("3175", "", 0);
    }

    static void subset(String s, String ans, int i) {
        if (i == s.length()) {
            //System.out.println(ans);
            StringTokenizer st = new StringTokenizer(ans);
            int j, n = st.countTokens();
            boolean final_ans = true;
            for (j = 0; j < n; j++) {
                String p = st.nextToken();
                final_ans = final_ans & isPrime(p);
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

    static boolean isPrime(String s) {
        
        int n=Integer.parseInt(s);
        if(n<2){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
            
            
        }
        return true;
    }

}

