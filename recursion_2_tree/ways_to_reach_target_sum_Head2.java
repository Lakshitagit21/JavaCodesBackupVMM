
package recursion_2_tree;


public class ways_to_reach_target_sum_Head2 {
    public static void main(String[] args) {
        int a[]={1,2,3,7,8,10};
        int target=10;
        
        System.out.println(ways(a,target));
    }
    static int ways(int a[],int target){
       return ways(a,target,0);
    }
    static int ways(int a[],int target,int i){
        if(i==a.length){
            if(target==0)
                return 1;
            else
                return 0;
        }
        else{
            return ways(a,target-a[i],i+1)+ways(a,target,i+1);
        }
    }
    
}
