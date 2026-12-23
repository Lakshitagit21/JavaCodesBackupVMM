
package recusion;


public class Linear_Search {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9};
        int num=22;
        searchT(a,num,0);
        int ans=searchH(a,num,0);
        System.out.println(ans);
    }
    static void searchT(int a[],int num,int i){
        if(a[i]==num){
            System.out.println("found at: "+i);
        }
      else  if(i==a.length-1){
            System.out.println("Not found");
        }
        else{
            searchT(a,num,i+1);
        }
    }
    static int searchH(int a[],int num,int i){
        if(a[i]==num){
          return i;
        }
      else  if(i==a.length-1){
            return -1;
        }
        else{
           return searchH(a,num,i+1);
        }
    }
    
    
}
