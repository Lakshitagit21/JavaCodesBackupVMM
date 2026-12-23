
package Matrix;

public class PascalTriangle {
    public static void main(String[] args) {
       
        pascal(4);

    }

    static void display(int a[][]) {
        int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(a[i][j]!=0)
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void pascal(int n){
        int a[][]=new int [n+1][n+1];
        a[0][0]=1;
        for(int i=1;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(i==j||j==0){
                    a[i][j]=1;
                }
                else{
                    a[i][j]=a[i-1][j-1]+a[i-1][j];
                }
            }
        }
        display(a);
    }

    }
