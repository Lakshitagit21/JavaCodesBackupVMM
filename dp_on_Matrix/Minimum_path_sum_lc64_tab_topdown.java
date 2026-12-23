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
public class Minimum_path_sum_lc64_tab_topdown {
 static int dp[][];
    public static void main(String[] args) {
        int a[][]={{1,3,1},{1,5,1},{4,2,1}};
        int M=a.length;
        int N=a[0].length;
        dp=new int[M][N];
       
        System.out.println(mincost(a,0,0,M,N));
    }
    static int mincost(int a[][],int i,int j,int m,int n){
        
     dp[m-1][n-1]= a[m-1][n-1];
     
     for(i=m-1;i>=0;i--){
         for(j=n-1;j>=0;j--){
              int down =Integer.MAX_VALUE/2,right=down;
              
              if(i==m-1 && j==n-1)
                  continue;
            
            if(i+1<=m-1)
                down=a[i][j]+dp[i+1][j];
            
            if(j+1<=n-1)
                right=a[i][j]+dp[i][j+1];
            
             dp[i][j]= Math.min(down,right);
         }
       
           
        }
     return dp[0][0];
    }
    
}

