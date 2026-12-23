
package Matrix;


public class VerticalWave {

    public static void main(String[] args) {
        int a[][] = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16},

        };
        System.out.println("orginal");
        display(a);
        wave2(a);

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
                    System.out.print(a[j][i] + " ");

                }

            } else {
                for (int j = 0; j < n; j++) {
                    System.out.print(a[j][i] + " ");
                }
            }

        }

    }
    static void wave2(int a[][]){
        int m = a.length;
        int n = a[0].length;
        for(int j=0;j<n;j++){
            if(j%2==0){
                for(int i=0;i<m;i++){
                    System.out.print(a[i][j]+" ");
                }
            }
            else{
                for(int i=m-1;i>=0;i--){
                    System.out.print(a[i][j]+" ");
                }
            }
        }
    }

}

    

