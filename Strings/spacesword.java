
package Strings;

import java.util.*;
public class spacesword {
    public static void main(String[] args) {
        String s="     heloo wolrd how      are   you       ";
        s=s.trim();
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' ' && (s.charAt(i+1)!=' ')){
                count++;
            }
            
            
        }
        if(s.length()>0){
                count=count+1;
            }
        System.out.println("words "+ count);
    }
}
