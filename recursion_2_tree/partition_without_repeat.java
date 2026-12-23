/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

/**
 *
 * @author lakshitasodhi
 */
public class partition_without_repeat {

    public static void main(String[] args) {
        int n = 4;
        partition(n,n, "");
    }

    static void partition(int n, int max,String ans) {
        if (n == 0) {
            System.out.println(ans);
        } else {
            for (int i = n; i >= 1; i--) {
                if(i<=max){
                    
                
                partition(n - i, i,ans + i + " ");
                }
            }
        }

    }

}
