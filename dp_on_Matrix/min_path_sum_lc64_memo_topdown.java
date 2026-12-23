/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_on_Matrix;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class min_path_sum_lc64_memo_topdown {
    static int dp[][];
 public static void main(String[] args) {
        int a[][]={{1,3,1},{1,5,1},{4,2,1}};
        int M=a.length;
        int N=a[0].length;
        dp = new int[M][N];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        System.out.println(mincost(a,M-1,N-1));
    }
     static int mincost(int a[][],int m,int n){
         if(m==0 &&n==0) return dp[0][0]= a[m][n];
         else{
             if(dp[m][n]!=-1)
                 return dp[m][n];
             int up=Integer.MAX_VALUE,left=up;
             
             if(m>0)
                 up=a[m][n]+mincost(a, m-1, n);
             if(n>0)
                 left=a[m][n]+mincost(a, m, n-1);
             
             return dp[m][n]= Math.min(up, left);
         }
     }
}
