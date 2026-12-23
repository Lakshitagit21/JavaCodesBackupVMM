package dp_on_Matrix;

public class no_of_paths_with_k_coins_head {

    public static void main(String[] args) {
        int a[][] = {{1, 2, 3}, {4, 6, 5}, {3, 2, 1}};
        System.out.println(ways(a, a.length - 1, a[0].length - 1, 12));
    }

    static int ways(int a[][], int i, int j, int k) {
        if (i == 0 && j == 0) {
            if (k - a[i][j] == 0) {
                return 1;
            } else {
                return 0;
            }
        } else {
            int up = 0, left = 0;
            if (i > 0 && k - a[i][j] >= 0) {
                up = ways(a, i - 1, j, k - a[i][j]);
            }
            if (j > 0 && k - a[i][j] >= 0) {
                left = ways(a, i, j - 1, k - a[i][j]);
            }
            return up + left;
        }

    }

}
