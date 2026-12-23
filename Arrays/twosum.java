package Arrays;

import java.util.*;

public class twosum {

    public static void main(String[] args) {
        int a[] = {1, 2, 7, 10, 9, 15, 8, 20};
        int target = 11;
        //method 1: O(n^2) => uses nested for loop
        System.out.println(method1(a, target));

        //method 2: O(2n) => uses HashSet
        System.out.println(method2(a, target));

    }

    //method 1: O(n^2) => uses nested for loop
    static boolean method1(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if ((a[i] + a[j] == target) && i != j) {
                    System.out.println(a[i] + ", " + a[j]);
                    return true;
                }
            }
        }
        return false;
    }

    //method 2: O(2n) => uses HashSet
    static boolean method2(int[] a, int target) {
        HashSet<Integer> hs = new HashSet<>();
        //copy data from array to HS
        //it also removes duplicates
        for (int i = 0; i < a.length; i++) {
            hs.add(a[i]);
        }

        for (int i = 0; i < a.length; i++) {
            int diff = target - a[i];
            if (hs.contains(diff) && diff != a[i]) {
                System.out.println(a[i] + ", " + diff);
                return true;
            }
        }

        return false;
    }
}