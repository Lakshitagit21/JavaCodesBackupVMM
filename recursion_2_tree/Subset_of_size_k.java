/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

/**
 *
 * @author lakshitasodhi
 */
public class Subset_of_size_k {
    public static void main(String[] args) {
        int k=2;
        subset("ABCde", "", 0,k);
        System.out.println("AT most size k .........");
        subsetAtMost("ABCde", "", 0,k);
    }

    static void subset(String s, String ans, int i,int k) {
        if (i == s.length()) {
            if(ans.length()==k)
            System.out.println(ans);
        } else {
            char ch = s.charAt(i);
            //choose
            subset(s, ans + ch, i + 1,k);
            //not choose
            subset(s, ans, i + 1,k);
        }
    }
    // atmost size k
    static void subsetAtMost(String s, String ans, int i,int k) {
        if (i == s.length()) {
            if(ans.length()<=k)
            System.out.println(ans);
        } else {
            char ch = s.charAt(i);
            //choose
            subsetAtMost(s, ans + ch, i + 1,k);
            //not choose
            subsetAtMost(s, ans, i + 1,k);
        }
    }

}

   