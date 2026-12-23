
package Matrix;


public class lc74 {
     public static void main(String[] args) {
      int a[][] = {
            {3},
             {2}
//            {4,5,6},
//            {7,8,9}
           

        };
         System.out.println(searchMatrix(a,3));
     }
        public static boolean searchMatrix(int[][] a, int target) {
            int m=a.length;
            int n=a[0].length;
            for(int i=0; i<m;i++){
             for(int j=0;j<n;j++){
                 
                    if(a[i][j]==target){
                        return true;
                       
                    }
             }
             
         }
            return false;
        
        
    
    }
}
//public boolean searchMatrix(int[][] a, int target) {
//        int m = a.length, n = a[0].length;
//        int i;
//        int beg, end, mid;
//
//        for (i = 0; i < m; i++) {
//            // apply binary search in a[i]
//            beg = 0;
//            end = n - 1;
//            mid = (beg + end) / 2;
//            while (beg <= end) {
//                mid = (beg + end) / 2;
//                if (a[i][mid] == target) {
//                    return true;
//                } else if (target > a[i][mid]) {
//                    beg = mid + 1;
//                } else {
//                    end = mid - 1;
//                }
//            }
//        }
//        return false;
//    }
