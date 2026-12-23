
package recusion;


public class BinarySearch {
    public static void main(String[] args) {
         int a[]={1,2,3,4,5,6,7,8,9};
        int num=2;
        binT(a,num,0,a.length-1);
        int ans=binH(a,num,0,a.length-1);
        System.out.println(ans);
    }
    static void binT(int a[],int ele,int l,int u){
        int mid=(l+u)/2;
        if(a[mid]==ele){
            System.out.println("found at: "+mid);
        }
        else if(l>u){
            System.out.println("not found");
        }
        else{
            if(ele>a[mid]){
                l=mid+1;
                
            }
            else{
                u=mid-1;
            }
            binT(a,ele,l,u);
        }
    }
    static int binH(int a[],int ele,int l,int u){
        int mid=(l+u)/2;
        if(a[mid]==ele){
           return mid;
        }
        else if(l>u){
           return -1;
        }
        else{
            if(ele>a[mid]){
                l=mid+1;
                
            }
            else{
                u=mid-1;
            }
          return  binH(a,ele,l,u);
        }
    }
}
