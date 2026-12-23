
package dp_on_Matrix;

/**
 *
 * @author lakshitasodhi
 */
public class flood_fill_lc733 {
    public static void main(String[] args) {
        
        int image[][]={{1,1,1},{1,1,0},{1,0,1}};
        System.out.println("orig");
        print(image);
        
        System.out.println("after flood fill");
        int ans[][]=floodFill(image,1,1,2);
        print(ans);
        
    }
    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old_color=image[sr][sc];
        int new_color=color;;
        int m=image.length,n=image[0].length;
        change(image,sr,sc,old_color,new_color,m,n);
        return image;
    }
    static void change(int a[][],int i,int j, int old_color,int new_color, int m,int n){
        if(a[i][j]==new_color){
            //do nothing
        }
        else{
            if(a[i][j]==old_color){
                a[i][j]=new_color;
                
                //go up
                if(i>0)
                change(a, i-1, j, old_color, new_color, m, n);
                
                //go left
                if(j>0)
                   change(a, i, j-1, old_color, new_color, m, n);
                
                //go down
                
                if(i+1<=m-1)
                    change(a, i+1, j, old_color, new_color, m, n);
                
                //go right
                if(j+1<=n-1)
                    change(a, i, j+1, old_color, new_color, m, n);
            }
        }
    }
    
    static void print(int a[][]){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    }
    
}
