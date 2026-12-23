package Arrays;
import java.util.*;
public class multiple_missing_num {

    public static void main(String[] args) {
        int a[] = {1, 2, 3, 5, 6, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 20};
        int n = 20;
        print(a, n);
        logic2(a,n);
    }

    static void print(int a[], int n) {
        boolean b[] = new boolean[n + 1];

        for (int i = 0; i < a.length; i++) {
            int num = a[i];
            b[num] = true;

        }
        for (int i = 1; i < b.length; i++) {
            if (b[i] == false) {

                System.out.print(i+" ");
                System.out.println();
            }
        }
    }
    static void logic2(int a[], int n){
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<a.length;i++){
            hs.add(a[i]);
        }
        for(int i=1;i<=n;i++){
            if(!hs.contains(i)){
                System.out.print(i+" ");
            }
        }
    }
}
