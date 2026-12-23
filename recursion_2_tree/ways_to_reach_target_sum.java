package recursion_2_tree;

public class ways_to_reach_target_sum {

    public static void main(String[] args) {
        int a[] = {1, 2, 3, 7, 8, 10};
        int target = 10;
        num(a, 0, 0, "", target);

    }

    static void num(int a[], int sum, int i, String ans, int target) {
        if (i == a.length) {
            if (sum == target) {
                System.out.println(ans);
            }
        } else {
            //include
            num(a, sum + a[i], i + 1, ans + a[i]+" ", target);
            //dont include
            num(a, sum, i + 1, ans, target);
        }
    }

}
