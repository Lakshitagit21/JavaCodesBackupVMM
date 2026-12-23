
package greedy_algo;

import java.util.*;


public class Coin_chnage {
    public static void main(String[] args) {
        int N=43;
        System.out.println(minPartition(N));
    }
     static List<Integer> minPartition(int N)
    {
        // code here
        Integer a[]={2,5,1,10,500,200,100,2000,50,20};
        return calculate(N,a);
    }
     
      static List<Integer> calculate(int N,Integer a[]){
          //sort in dec order
          Arrays.sort(a,(o1,o2)->{return o2-o1;});
          ArrayList<Integer> al=new ArrayList<>();
          int i=0,count=0;
          
          while(true){
              if(N-a[i]>0){
                  al.add(a[i]);
                  count++;
                  N=N-a[i];
              }
              else if(N-a[i]==0){
                  al.add(a[i]);
                  count++;
                  break;
              }
            
              else{
                  i++;
              }
          }
          return al;
      }
}
