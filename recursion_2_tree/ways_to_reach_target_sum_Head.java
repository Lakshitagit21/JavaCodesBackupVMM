package recursion_2_tree;

public class ways_to_reach_target_sum_Head {

    // output : count =4;
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 7, 8, 10};
        int target = 10;
        int count = ways(a, target);
        System.out.println("count: " + count);

    }

    static int ways(int a[], int target) {
        int count[] = {0};
        ways(a, target, 0, count);
        return count[0];
    }
    //reference variable instead of global variable

    static void ways(int a[], int target, int i, int count[]) {
        if (i == a.length) {
            if (target == 0) {
                count[0]++;
            }
        } else {
            //include
            ways(a, target - a[i], i + 1, count);
            //dont include
            ways(a, target, i + 1, count);
        }

    }

}
