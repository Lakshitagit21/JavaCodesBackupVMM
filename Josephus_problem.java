
import java.util.ArrayList;


public class Josephus_problem {
    public static void main(String[] args) {
        int n=7;
        int k=3;
        System.out.println(find(n,k));
    }
    static int find(int n,int k){
        if(n==1){
            return 1;
        }
        else{
            int i;
            ArrayList<Integer> al=new ArrayList<>();
            for(i=1;i<=n;i++){
                al.add(i);
            }
            i=-1;
            while(true){
                i=(i+k)%al.size();
                al.remove(i);
                if(al.size()==1){
                    break;
                }
                else{
                    i=i-1;
                }
            }
             return al.get(0);
        }
       
    }
    
}
