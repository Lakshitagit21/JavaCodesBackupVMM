
package recusion;


public class Sum_of_Array {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        int l=a.length;
        sumT(a,l-1,0);
        int sum=sumH(a,l-1);
        System.out.println("sum = "+sum);
    }
    static void sumT(int a[],int i,int sum){
        if(i==-1){
            System.out.println(sum);
        }
        else{
            sum=sum+a[i];
            sumT(a,i-1,sum);
        }
    }
    static int sumH(int a[],int i){
        if(i==-1){
            return 0;
        }
        else{
            return( a[i]+ sumH(a,i-1));
        }
    }
}
