
package recusion;


public class Check_array_is_sorted_or_not {
    public static void main(String[] args) {
         int a[]={1,2,3,4,5,6,7,18,9};
         sortedT(a,0);
         boolean ans=sortedH(a,0);
         System.out.println(ans);
    }
    static void sortedT(int a[],int i){
        if(i==a.length-1){
            System.out.println("true");
        }
        
            else if(a[i]>a[i+1]){
                System.out.println("false");
            }
            else{
                sortedT(a,i+1);
            }
        }
     static boolean sortedH(int a[],int i){
        if(i==a.length-1){
           return true;
        }
        
            else if(a[i]>a[i+1]){
               return false;
            }
            else{
              return  sortedH(a,i+1);
            }
        }
    }
    

