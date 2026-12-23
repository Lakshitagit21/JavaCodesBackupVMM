
package Matrix;

import java.util.*;
import java.util.List;
public class lc118 {
    public static void main(String[] args) {
        List<List<Integer>> generate1 = generate(4);
        System.out.println(generate1);
    }
    
     static public List<List<Integer>> generate(int n) {
        List<List<Integer>> mainList= new ArrayList<>();
        
         int a[][]=new int [n+1][n+1];
        a[0][0]=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j||j==0){
                    a[i][j]=1;
                }
                else{
                    a[i][j]=a[i-1][j-1]+a[i-1][j];
                }
            }
        }
        
          for(int i=0;i<n;i++){
              List<Integer> al =new ArrayList<>();
              for(int j=0;j<n;j++){
                  if(a[i][j]!=0)
                  al.add(a[i][j]);
              }
              mainList.add(al);
              
          }
        
        return mainList;
    }
}
//package matrix;
//
//import java.util.*;
//
//public class Pascal_Traingle_Leetcode118 
//{
//    public static void main(String[] args) 
//    {
//        int N = 5;
//        
//        System.out.println(generate(N));
//    }
//   
//    public static List<List<Integer>> generate(int N)
//    {
//        N = N-1;
//        
//        int a[][] = new int[N+1][N+1];
//        
//        List<List<Integer>> mainlist = new ArrayList<>();
//        
//        a[0][0] = 1;    // set element of row 0
//        
//        ArrayList<Integer> row0 = new ArrayList<>();
//        row0.add(a[0][0]);
//        mainlist.add(row0);
//        
//        for(int i=1; i<N+1; i++)         // Row
//        {
//            List<Integer> al = new ArrayList<>();
//            
//            for(int j=0; j<=i ; j++)   // Generate Numbers of paticular row
//            {
//                if(j==0 || i==j)
//                {
//                    a[i][j] = 1;
//                    al.add(a[i][j]);
//                }
//                else
//                {
//                    a[i][j] = a[i-1][j-1] + a[i-1][j];
//                    
//                    al.add(a[i][j]);
//                }
//            }
//            
//            //System.out.println(al);
//            mainlist.add(al);
//        }
//        
//        return mainlist;
//    }
//    
//    
//    
//   
//}
//    
//
