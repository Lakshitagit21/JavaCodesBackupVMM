
package Algorithms;

import java.util.Arrays;


public class insertion_sort_strings {
    public static void main(String[] args) {
         String a[]={"arsh","avi","laksh","kartika","dhanu","gulu"};
        System.out.println("after sorting");
        insertionsort(a);
        System.out.println(Arrays.toString(a));
    }

    static void insertionsort(String a[]) {
        int i, j, l = a.length;
        String t;
        for (i = 1; i <= l - 1; i++) {
            t = a[i];

            //find insertion point
            for (j = i - 1; j >= 0; j--) {
                if (a[j].compareTo(t) >0) {
                    a[j + 1] = a[j];  //shift larger number to next location

                } else {
                    break;
                }

            }
            a[j + 1] = t;
        }
    }
}
