/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dp_on_Matrix;


public class Minimum_path_sum_lc64_head_bottomup {
    public static void main(String[] args) {
        int a[][]={{1,3,1},{1,5,1},{4,2,1}};
        int M=a.length;
        int N=a[0].length;
        System.out.println(mincost(a,0,0,M,N));
    }
    static int mincost(int a[][],int i,int j,int m,int n){
        if(i==m-1 && j==n-1){
            return a[i][j];
        }
        else{
            int down =Integer.MAX_VALUE/2,right=down;
            
            if(i+1<=m-1)
                down=a[i][j]+mincost(a, i+1, j, m, n);
            
            if(j+1<=n-1)
                right=a[i][j]+mincost(a, i, j+1, m, n);
            
            return Math.min(down,right);
        }
    }
    
}
