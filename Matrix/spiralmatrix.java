
package Matrix;


public class spiralmatrix {
    public static void main(String[] args) {
        spiral(5);
    }
    static void spiral(int n){
        int a[][]=new int[n][n];
        int i,j,k=1;
        int rowMin=0,rowMax=n-1,colMin=0,colMax=n-1;
        while(rowMin<=rowMax){
            
            //left to right
            for(j=colMin;j<=colMax;j++){
                a[rowMin][j]=k;
                k++;
            }
            rowMin++;
            //up to down
            for(i=rowMin;i<=rowMax;i++){
                a[i][colMax]=k;
                k++;
            }
            colMax--;
            //right to left
            for(j=colMax;j>=colMin;j--){
                a[rowMax][j]=k;
                k++;
            }
            rowMax--;
            //down to up
            for(i=rowMax;i>=rowMin;i--){
                a[i][colMin]=k;
                k++;
            }
            colMin++;
            
        }
        
        display(a);
    }
    static void display(int a[][]) {
        int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }
    }
    
}
