/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package company_pyq;

import java.util.*;


public class camel {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s=sc.nextLine();
        
        ArrayList<String> al=new ArrayList<>();
        String p="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isUpperCase(ch)){
                al.add(p);
                p="";
                p+=ch;
            }
            else if(i==s.length()-1 && p!=""){
                p+=ch;
                al.add(p);
            }
            else{
                p+=ch;
            }
            
        }
        p="";
        //System.out.println(al);
        for(String t: al){
            for(int i=0;i<t.length();i++){
                char ch=t.charAt(i);
                if(Character.isUpperCase(ch)){
                    
                    p=p+Character.toLowerCase(ch);
                }
                if(Character.isLowerCase(ch)) {
                    
                    p=p+Character.toUpperCase(ch);
                }
                
            }
            System.out.println(p);
                p="";
            
        }
    }
    
}
