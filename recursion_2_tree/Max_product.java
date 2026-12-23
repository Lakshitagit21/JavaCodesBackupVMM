/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion_2_tree;

import java.util.StringTokenizer;

/**
 *
 * @author lakshitasodhi
 */
public class Max_product {
    public static void main(String[] args) {
        int max[]={0};
        partition(8,"",max);
        System.out.println(max[0]);
    }
    static void partition(int n,String ans,int max[]){
        if(n==0){
           // System.out.println(ans);
            maxi(ans,max);
        }
        else{
            for(int i=n;i>=1;i--){
                partition(n-i,ans+i+" ",max);
            }
        }
        
    }
    static void maxi(String ans,int max[]){
       StringTokenizer st=new StringTokenizer(ans);
       int n=st.countTokens();
       int prod=1;
       for(int i=1;i<=n;i++){
           prod*=Integer.parseInt(st.nextToken());
           
           
       }
       if(prod>max[0]){
           max[0]=prod;
       }
    }
    
    
}
