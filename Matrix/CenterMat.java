package Matrix;

import java.util.Scanner;

public class CenterMat {

    public static void main(String[] args) {

      
        int a[][] = {{9, 9, 9, 9, 9, 9},
        {2, 2, 2, 2, 2, 2},
        {4, 4, 4, 4, 4, 4},
        {5, 5, 5, 5, 5, 5},
        {7, 7, 7, 7, 7, 7}

        };
        System.out.println("orginal");
        display(a);
        int b[][] = center(a);
        System.out.println("center");
        display(b);

    }

    static void display(int a[][]) {
        int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
    }

    static int[][] center(int a[][]) {
        int m = a.length,
                n = a[0].length;
        int b[][] = new int[m - 2][n - 2];
        for (int i = 1; i <= m - 2; i++) {
            for (int j = 1; j <= n - 2; j++) {
                b[i - 1][j - 1] = a[i][j];
            }

        }
        return b;
    }
}
