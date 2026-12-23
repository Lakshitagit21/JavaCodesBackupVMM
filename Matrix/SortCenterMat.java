package Matrix;
import java.util.*;

public class SortCenterMat {

    public static void main(String[] args) {
        int a[][] = {
        {9, 9, 9, 9, 9, 9},
        {5, 5, 4, 7, 5, 5},
        {2, 2, 2, 1, 2, 2},
        {4, 4, 7, 4, 8, 4},
        
        {7, 7, 7, 7, 7, 7}

        };
        System.out.println("orginal");
        display(a);
        int b[][] = sort(a);
        System.out.println("--Sorting--");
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
    static int[][] sort(int a[][]){
         int m = a.length;
        int n = a[0].length;
         int c[]=new int[(m-2)*(n-2)];
         int k=0;
         for (int i = 1; i <=m-2; i++) {
            for (int j = 1; j <=n-2; j++) {
                c[k]=a[i][j];
                k++;
            }
            
            }
         Arrays.sort(c);
         k=0;
         for (int i = 1; i <=m-2; i++) {
            for (int j = 1; j <=n-2; j++) {
                a[i][j]=c[k];
                k++;
            }
            
            }
         return a;
    }

}
