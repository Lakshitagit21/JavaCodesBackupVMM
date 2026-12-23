package recursion_2_tree;
//very imp

import java.util.Arrays;

public class Subset_of_array {

    public static void main(String[] args) {
        int a[] = {1, 2, 3};
      
        subsetavi(a, "", 0);

    }
  
    static void subsetavi(int a[], String s, int i) {
        if (i == a.length) {
//            System.out.println(s);
//issmei array string type ka hoga so dont use this
            String ans[] = s.split(",");
            System.out.println(Arrays.toString(ans));
        } else {
            int num = a[i];
            //choose
            subsetavi(a, s + num + ",", i + 1);
            //not choose
            subsetavi(a, s, i + 1);
        }
    }

}
