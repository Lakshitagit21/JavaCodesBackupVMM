package dp_on_Matrix;

public class no_of_paths_with_k_coins_memo {
static long dp[][][];
    public static void main(String[] args) {
        int a[][] = {{1, 2, 3}, {4, 6, 5}, {3, 2, 1}};
       
        System.out.println(numberOfPath(a.length, 12, a));
    }
   static long numberOfPath(int n, int target, int [][]arr) {
        // code here
        int M=n;
        int N=n;
        dp=new long[M][N][target+1];
        
        for(int i=0;i<=M-1;i++){
            for(int j=0;j<=N-1;j++){
                for(int k=0;k<=target;k++){
                    dp[i][j][k]=-1;
                }
            }
        }
        return ways(arr, M-1, N-1, target);
    }

    static long ways(int a[][], int i, int j, int k) {
        if (i == 0 && j == 0) {
            if (k - a[i][j] == 0) {
                return dp[0][0][0]= 1;
            } else {
                return dp[0][0][k]= 0;
            }
        } else {
            if(dp[i][j][k]!=-1){
                return dp[i][j][k];
            }
            long up = 0, left = 0;
            if (i > 0 && k - a[i][j] >= 0) {
                up = ways(a, i - 1, j, k - a[i][j]);
            }
            if (j > 0 && k - a[i][j] >= 0) {
                left = ways(a, i, j - 1, k - a[i][j]);
            }
            return dp[i][j][k]=up + left;
        }

    }

}
