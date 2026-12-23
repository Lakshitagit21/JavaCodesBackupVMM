
import java.util.*;

class integer_break {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0 || n > 100) {
            System.out.println("wrong ans");

        } else {
            int a[] = new int[n];
            for (int i = 0; i < a.length; i++) {
                a[i] = i + 1;
            }
            System.out.println(ways(a, n, n-1 ));
        }

    }

    static int ways(int a[], int target, int n) {

        if (target == 0) {
            return 1;
        } else if (n == 0) {
            return 0;
        } else {
            int index = n - 1;
            int ans1 = 0, ans2 = 0;
            if (target - a[index] >= 0) {
                ans1 = a[index] * ways(a, target - a[index], n);
            }
            ans2 = ways(a,target, n - 1);
            return Math.max(ans1, ans2);
        }
    }

}
