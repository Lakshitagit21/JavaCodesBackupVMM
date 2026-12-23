package Arrays;


public class palindrome_array {
    public static void main(String[] args) {
        int a[]={1,2,3,2,1};
        System.out.println(check(  a));
    }
   static boolean check(int a[]){
       int i=0,j;
       j=a.length-1;
       int flag=0;
       while(i<j){
           if(a[i]!=a[j]){
               
               flag=1;
               break;
           }
           i++;
           j--;
          
       }
        if(flag==0){
               return true;
           }
           else 
               return false;
       
   } 
}
