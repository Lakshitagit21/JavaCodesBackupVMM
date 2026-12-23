
package Matrix;
import java.util.*;


public class SortMat {
    public static void main(String[] args) {
         int a[][] = {{9, 9, 9, 9, 9, 9},
        {2, 2, 2, 2, 2, 2},
        {4, 4, 4, 4, 4, 4},
        {5, 5, 5, 5, 5, 5},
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
        int c[]=new int[m*n];
        int k=0;
         for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                c[k]=a[i][j];
                k++;
            }
            
            }
         Arrays.sort(c);
         k=0;
         for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j]=c[k];
                k++;
            }
            
            }
         return a;
    }
    
}
