/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

/**
 *
 * @author lakshitasodhi
 */
public class Cut_strings_subset {
     public static void main(String[] args) {
        subset("ABC", "", 0);
    }

    static void subset(String s, String ans, int i) {
        if (i == s.length()) {
            System.out.println(ans);
        }
       // taki ek hi branch bane
        else if(i==s.length()-1){
             char ch = s.charAt(i);
             subset(s,ans+ch,i+1);
        }
        
        else {
            char ch = s.charAt(i);
            //choose
            subset(s, ans+ch+".", i + 1);
            //not choose
            subset(s, ans+ch, i + 1);
            //SUBSET OF STRING AUR ISSMEI FARAK YEH HAI KI ISSMEI HUM ANS+CH KAR RAHE HAI
        }
    }
    
}
