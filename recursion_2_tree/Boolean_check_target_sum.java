package recursion_2_tree;

public class Boolean_check_target_sum {

    public static void main(String[] args) {
        int a[] = {1, 2, 3, 7, 8, 10};
        int target = 10;

        System.out.println(ways(a, target));
    }

    static boolean ways(int a[], int target) {
        return ways(a, target, 0,"");
    }

    static boolean ways(int a[], int target, int i,String ans) {
        if (i == a.length) {
            if (target == 0) {
                System.out.println(ans +" true");
                return true;
            } else {
                System.out.println("X "+false);
                return false;
            }
        } else {
            //ek branch true hone par next branch check hogi hi nahi
            return ways(a, target - a[i], i + 1,ans+a[i]+" ") || ways(a, target, i + 1,ans);
        }
    }

}
