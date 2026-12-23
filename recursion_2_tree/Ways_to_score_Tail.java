/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

public class Ways_to_score_Tail {
    public static void main(String[] args) {
        int a[]={1,3,5};
        ways(13,"",a);
        System.out.println("---------------------------------");
        ways2(13,"");
    }
    static void ways(int target,String ans,int a[]){
        if(target==0){
            System.out.println(ans);
        }
        else if(target<0){
            return;
        }
        else{
            for(int i=0;i<a.length;i++){
                ways(target-a[i],ans+a[i]+" ",a);
            }
        }
    }
    static void ways2(int target,String ans){
        if(target==0){
            System.out.println(ans);
        }
        else if(target<0){
            return;
        }
        else{
      
                ways2(target-1,ans+1+" ");
                 ways2(target-3,ans+3+" ");
                  ways2(target-5,ans+5+" ");
            
        }
    }
}
