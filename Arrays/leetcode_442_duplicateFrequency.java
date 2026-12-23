package Arrays;



import java.util.*;

public class leetcode_442_duplicateFrequency {
    public static void main(String[] args) {
          int a[]={1,2,2,3,2,3,4,5,6,7};
        System.out.println(duplicate(a));
    }
    static List<Integer> duplicate(int a[]){
        HashMap<Integer,Integer>hm=new HashMap<>();
         for(int i=0;i<a.length;i++){
             int num=a[i];
             if(hm.get(num)==null){
                 hm.put(num,1);
             }
             else{
                 int val=hm.get(num);
                 val++;
                 hm.put(num, val);
                 
             }
         }
         ArrayList<Integer> al= new ArrayList<>();
         Set<Integer>keys= hm.keySet();
         for(int p:keys){
             if(hm.get(p)>1){
                 System.out.println(p+"-->"+hm.get(p));
                 al.add(p);
             }
         }
         return al;
    }
    
}
