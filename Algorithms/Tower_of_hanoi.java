
package Algorithms;

public class Tower_of_hanoi {
  static  int count=0;
    public static void main(String[] args) {
        int N=4;
        move(N,"A","B","C");
        System.out.println("No. of steps "+ count);
        
    }
    static void move(int N,String src,String temp, String dest){
        count++;
        if(N==1){
            System.out.println("Move disk 1 from "+src+" to "+dest);
        }
        else{
            move(N-1,src,dest,temp);
            System.out.println("Move disk "+N+" from "+ src+" to "+dest);
            move(N-1,temp,src,dest);
        }
    }
    
}
