package Arrays;


public class monotonic_lc_896 {
    public static void main(String[] args) {
        int a[]={1,3,2};
        System.out.println(isMonotic(a));
      
    }
     static boolean isMonotic(int a[]){
        return isAscending(a)||isDescending(a);
    }
     static boolean isAscending(int a[]){
         boolean ans=true;
         for(int i=0;i<a.length-1;i++){
             ans=ans &&(a[i]<=a[i+1]);
             if(ans==false){
                 break;
             }
         }
         return ans;
     }
      static boolean isDescending(int a[]){
         boolean ans=true;
         for(int i=0;i<a.length-1;i++){
             ans=ans &&(a[i]>=a[i+1]);
             if(ans==false){
                 break;
             }
         }
         return ans;
     }
    
}
