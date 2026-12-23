package greedy_algo;

/**
 *
 * @author lakshitasodhi
 */

///wrong
import java.util.*;
public class Fractional_knapsack {

    public static void main(String[] args) {
//        int val[] = {10, 5, 15, 7, 6, 18, 3};
//        int wt[] =  {2, 3, 5, 7, 1, 4, 1};
        int val[] = {60,100,120};
        int wt[] =  {10,20,30};
        int W=50;
        System.out.println(maxProfit(val,wt,W));
    }
    
    static double maxProfit(int val[],int wt[],int W){
        int n=wt.length;
        ArrayList<item> al=new ArrayList<>();
        for(int i=0;i<=n-1;i++){
            al.add(new item(val[i],wt[i]));
        }
        //Arrange elements with higher value per gram
        Collections.sort(al);
        System.out.println(al);
        
        double profit=0;
        //now based on ratio find 
        for(int i=0;i<=al.size()-1;i++){
            item item=al.get(i);
            //can pick full item
            if(W-item.weight>0){
                profit=profit+(int) item.val;
                W=W-(int)item.weight;
            }
            else{
                double fraction = W/item.weight;
                
                W= W-(int)(fraction*item.weight);
                profit = profit+ (fraction*item.val);
                break;
                
            }
        }
        return profit;
        
    }
    
    static class item implements Comparable<item>{
        double val;
       double weight;
        double ratio;

        public item(int val,int weight) {
            this.val = val;
            this.weight = weight;
           ratio=this.val/this.weight;
        }

        @Override
        public int compareTo(item o) {
            if(o.ratio-this.ratio>0)
                return 1;
            else if(o.ratio-this.ratio<0)
                return -1;
            else 
                return 0;
            
        }

        @Override
        public String toString() {
            return "("+this.val+","+this.weight+": "+this.ratio+")";
        }
        
        
        
        
        
    }

}
