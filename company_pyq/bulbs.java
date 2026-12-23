/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package company_pyq;

import java.util.*;

/**
 *
 * @author lakshitasodhi
 */
public class bulbs {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String sa[]=s.split(",");
        int a[]=new int[sa.length];
        int k=0;
        for(String p: sa){
            a[k]=Integer.parseInt(p);
            k++;
        }
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 0) {
                a[i] = 1;
                count++;
                for (int j = i+1; j < a.length; j++) {
                        if(a[j]==0){
                            a[j]=1;
                        }
                        else {
                            a[j]=0;
                        }
                }
            }

        }
        System.out.println(Arrays.toString(a));
        System.out.println(count);
    }

}
