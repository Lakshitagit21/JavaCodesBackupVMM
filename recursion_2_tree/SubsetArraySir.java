package recursion_2_tree;
//very imp

import java.util.Arrays;
import java.util.StringTokenizer;

public class SubsetArraySir {

    public static void main(String[] args) {
        int a[] = {1, 2, 3};
       
       subsets(a);
       

    }
    static void subsets(int a[]){
        subsets(a,"",0);
    }
    static void subsets(int a[],String ans,int i){
        if(i==a.length){
            int b[]=convertToIntArray(ans);
            
            System.out.println(Arrays.toString(b));
            
        }
        else{
            int num=a[i];
            //include
            subsets(a,ans+num+" ",i+1);
            //not include
            subsets(a,ans,i+1);
        }
    }
static int[] convertToIntArray(String s){
    s=s.trim();
    if(s.equals(" ")){
        int a[]=new int[0];
        return a;
    }
    else{
        StringTokenizer st=new StringTokenizer(s);
        int n=st.countTokens();
        int a[]=new int[n];
        for(int i=0;i<=n-1;i++){
            a[i]=Integer.parseInt(st.nextToken());
        }
        return a;
    }
}
    

}

