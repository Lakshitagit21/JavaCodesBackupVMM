
package Strings;


public class frequencyOfEachChar {
    public static void main(String[] args) {
        String s="hello how are you";
        frequency(s);
    }
    static void frequency(String s){
        int i,j,k,count,l=s.length();
        boolean found;
        for(i=0;i<l;i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                found=false;
                for(k=i-1;k>=0;k--){
                    if(s.charAt(k)==ch){
                        found=true;
                        break;
                    }
                }
                if(!found){
                    count=1;
                    for(j=i+1;j<l;j++){
                    if(s.charAt(j)==ch){
                        count++;
                        
                    }
                }
                    System.out.println(ch+" "+ count);
                }
            }
            
        }
    }
    }
    

