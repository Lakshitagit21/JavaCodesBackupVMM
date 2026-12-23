
package Matrix;




public class UpperHalf {
    public static void main(String[] args) {
        int a[][]={{1,2,3},{4,5,6},{7,8,9}};
         display(3,a);
    }
    static void display(int n,int a[][]){
          for(int i=0; i<n;i++){
             for(int j=0;j<n;j++){
                 
                 if(i<=j){
                     System.out.print( a[i][j]);
                 }
                 else{
                    System.out.print( " "); 
                 }
             }
              System.out.println();
         }
     }
}
