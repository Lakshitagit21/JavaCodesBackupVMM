package Matrix;

public class MagicSquare {

    public static void main(String[] args) {
        int n = 3;
   if(n%2==0){
       System.out.println("N should be odd");
   }
   else{
        magic(n);
   }
       
    }

//    static void magic(int n) {
//        int a[][] = new int[n][n];
//        int k = 1;
//        a[0][n / 2] = k;
//        k++;
//        int i = 0, j = n / 2;
//
//        for (k = 2; k <= n * n; k++) {
//            i = i - 1;
//            j = j + 1;
//            if (i == -1 && j == n) {
//                a[i + 2][j - 1] = k;
//                i = i + 2;
//                j = j - 1;
//                continue;
//
//            }
//            if (i < 0) {
//                i = n - 1;
//                a[i][j] = k;
//               continue;
//
//            }
//            if (j >= n) {
//                j = 0;
//                a[i][j] = k;
//                continue;
//
//            }
//            if (a[i][j] == 0) {
//                a[i][j] = k;
//                continue;
//
//            }
//            if (a[i][j] != 0) {
//                i = i + 1 + 1;
//                j = j - 1;
//                a[i][j] = k;
//               continue;
//              
//            }
//
//        }
//
//        display(a);
//    }
     static void magic(int n) {
        int a[][] = new int[n][n];
        int k = 1;
        a[0][n / 2] = k;
        k++;
        int i = 0, j = n / 2,orig_i,orig_j;
        while(true){
            orig_i=i;
            orig_j=j;
            i=i-1;
            j=j+1;
            
            if(i==-1){
                i=n-1;
            }
            if(j==n){
                j=0;
            }
            if(a[i][j]==0){
                a[i][j]=k;
                k++;
            }
            else{
                //backtrack
                i=orig_i;
                j=orig_j;
                //one row down
                i=i+1;
                a[i][j]=k;
                k++;
            }
            
           if(k>n*n){
               break;
           } 
        }
        
        display(a);
     }

    static void display(int a[][]) {
        int m = a.length;
        int n = a[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }

}
