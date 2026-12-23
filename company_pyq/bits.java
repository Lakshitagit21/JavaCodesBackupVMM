
package company_pyq;

import java.util.*;


public class bits {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        String ans="";
        
        while(n>0){
            int rem=n%2;
            ans=rem+ans;
            n=n/2;
        }
        System.out.println(ans);
        
       int a[]=new int[ans.length()];
       for(int i=0;i<ans.length();i++){
           a[i]=ans.charAt(i)-'0';
       }
       Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        int result=0;
        int p=0;
        for(int i=a.length-1;i>0;i--){
            int num=a[i]*(int)Math.pow(2,p);
            result+=num;
            p++;
        }
        System.out.println(result);
    }
    
}
