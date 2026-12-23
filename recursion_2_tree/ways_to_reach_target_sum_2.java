
package recursion_2_tree;

public class ways_to_reach_target_sum_2 {
    //WITHOUT SUM VARIABLE
    
public static void main(String[] args) {
        int a[] = {1, 2, 3, 7, 8, 10};
        int target = 10;
        ways(a, 0, "", target);

    }

    static void ways(int a[],  int i, String ans, int target) {
        if (i == a.length) {
            if ( target==0) {
                System.out.println(ans);
            }
        } else {
            //include
            ways(a,  i + 1, ans + a[i]+" ", target-a[i]);
            //dont include
            ways(a,  i + 1, ans, target);
        }
    }

}

