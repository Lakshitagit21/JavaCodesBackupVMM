/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_on_Matrix;

/**
 *
 * @author lakshitasodhi
 */
public class min_path_sum_lc64_head_topdown {
     public static void main(String[] args) {
        int a[][]={{1,3,1},{1,5,1},{4,2,1}};
        int M=a.length;
        int N=a[0].length;
        System.out.println(mincost(a,M-1,N-1));
    }
     static int mincost(int a[][],int m,int n){
         if(m==0 &&n==0) return a[m][n];
         else{
             int up=Integer.MAX_VALUE,left=up;
             
             if(m>0)
                 up=a[m][n]+mincost(a, m-1, n);
             if(n>0)
                 left=a[m][n]+mincost(a, m, n-1);
             
             return Math.min(up, left);
         }
     }
}
