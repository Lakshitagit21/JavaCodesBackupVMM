package Matrix;

public class horizontalWaveTraverse {

    public static void main(String[] args) {
        int a[][] = {
            {9, 9, 9, 9, 9, 9},
            {5, 5, 4, 7, 5, 5},
            {2, 2, 2, 1, 2, 2},
            {4, 4, 7, 4, 8, 4},
            {7, 7, 7, 7, 7, 7},
            {1, 2, 3, 4, 5, 6}

        };
        System.out.println("orginal");
        display(a);
        wave(a);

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

    static void wave(int a[][]) {
        int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            if (i % 2 != 0) {
                for (int j = n - 1; j >= 0; j--) {
                    System.out.print(a[i][j] + " ");

                }

            } else {
                for (int j = 0; j < n; j++) {
                    System.out.print(a[i][j] + " ");
                }
            }

        }

    }

}
