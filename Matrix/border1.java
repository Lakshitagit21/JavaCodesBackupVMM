
package Matrix;

public class border1 {
    public static void main(String[] args) {
         int a[][] = {
        {0,0,0,0,0,0},
        {0,0,0,0,0,0},
        {0,0,0,0,0,0},
        {0,0,0,0,0,0},
        {0,0,0,0,0,0}

        };
        System.out.println("orginal");
        display(a);
         border(a);
        System.out.println("--border--");
        display(a);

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
    static void border(int a[][]){
         int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(i==0||j==0||i==m-1||j==n-1)
                    a[i][j]=1;
            }
            }
    }
    }
    

