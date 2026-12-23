package Matrix;

import java.util.Scanner;

public class rotate90direct {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n");
        int n = sc.nextInt();
        int a[][] = new int[n][n];
        System.out.println("Enter values");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("orginal");
        display(n, a);
       int c[][]= rotate(a);
        System.out.println("after rotation");
        display(n, c);

    }

    static void display(int n, int a[][]) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
    }

    static int[][] rotate(int a[][]) {
        int n = a.length;
        int c[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n ; j++) {
                c[i][n - 1 - j] = a[j][i];
            }

        }
        return c;
    }
}
