package Matrix;

import java.util.Scanner;

public class rotate90anti {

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
        rotate(a);
        System.out.println("after rotation");
        display(n, a);

    }

    static void display(int n, int a[][]) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
    }

    static void trans(int a[][]) {
        int n = a.length, t;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i < j) {
                    t = a[i][j];
                    a[i][j] = a[j][i];
                    a[j][i] = t;
                }
            }
        }
    }

    static void rotate(int a[][]) {
        trans(a);
        int n = a.length,t;
        for (int j = 0; j < n; j++) {

            for (int i = 0; i < n / 2; i++) {
                t=a[i][j];
                a[i][j] = a[n - 1 - i][j];
                a[n-1-i][j]=t;

            }
        }
    }

}
