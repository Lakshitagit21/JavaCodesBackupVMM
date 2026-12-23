
package Matrix;

import java.util.Arrays;


public class lc498 {
    public static void main(String[] args) {
      int a[][] = {
            {3},
             {2}
//            {4,5,6},
//            {7,8,9}
           

        };
        System.out.println(Arrays.toString(findDiagonalOrder(a)));
    }
   
    public  static int[] findDiagonalOrder(int[][] a) {
//        int m=a.length;
//        int n=a[0].length;
//        int i=0,j=0;
//        int ar[]=new int[m*n];
//        int k=0;
//        ar[k]=a[0][0];
//          k++;
// j=j+1;//first element
// outer:
//       while(k<m*n){
//          
//           while(j>=0 && i<m){
//               if(k>=m*n){
//                break outer;
//            }
//            ar[k]=a[i][j];
//            k++;
//            i++;
//            j--;
//            
//           }            
//           if(i==m && j<=0){
//               i=m-1;
//               j=j+2;
//           }
//           if(j<0){
//                j=0;
//            
//            }
//           if(j>n){
//               j=n-1;
//           }
//            while(i>=0 && j<n){
//                 if(k>=m*n){
//                break outer;
//            }
//            ar[k]=a[i][j];
//            k++;
//            i--;
//            j++;
//           
//           } 
//            if(i==-1 && j==n){
//                i=1;
//                j=n-1;
//            }
//            if(k>m*n){
//                break;
//            }
//            //ar[k]=a[i][j];
//          
//        }
//        return ar;
//    }
     int m = a.length;
     int n = a[0].length;
        int i, j, k, index = 0;
        int l = m + n - 2;
        int ans[] = new int[m * n];
        //upper half
        for (k = 0; k <= l; k++) {
            if (k % 2 != 0) {   //when required sum is odd
                //straight direct loop and get elements with given sum ie k
                for (i = 0; i < m; i++) {
                    for (j = 0; j < n; j++) {
                        if (i + j == k) {
                            ans[index] = a[i][j];
                            index++;
                        }
                    }
                }
            } else {    //when required sum is even
                //reverse loop and get elements with given sum ie k
                for (i = m - 1; i >= 0; i--) {
                    for (j = n - 1; j >= 0; j--) {
                        if (i + j == k) {
                            ans[index] = a[i][j];
                            index++;
                        }
                    }
                }
            }
        }
        return ans;

    }
}

  

