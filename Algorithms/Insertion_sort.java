package Algorithms;

import java.util.Arrays;

public class Insertion_sort {

    public static void main(String[] args) {
        int a[] = {26, 17, 9, 3, 2, 8, 10};
        System.out.println("after sorting");
        insertionsort(a);
        System.out.println(Arrays.toString(a));
    }

    static void insertionsort(int a[]) {
        int i, j, t, l = a.length;
        for (i = 1; i <= l - 1; i++) {
            t = a[i];

            //find insertion point
            for (j = i - 1; j >= 0; j--) {
                if (a[j] > t) {
                    a[j + 1] = a[j];  //shift larger number to next location

                } else {
                    break;
                }

            }
            a[j + 1] = t;
        }
    }

}
