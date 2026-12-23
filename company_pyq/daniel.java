package company_pyq;

import java.util.*;

public class daniel {

    static ArrayList<String> al = new ArrayList();
    static int maincount = 0;

    public static void main(String[] args) {
        int a[] = {1, 5, 2, 4, 7};
        int b[] = {7, 9, 6};
        subset(a, b.length, 0, "", 0);
        // System.out.println(al);
        part(b);
        System.out.println(maincount);
        
    }

    static void subset(int a[], int k, int i, String ans, int count) {
        if (i == a.length) {
            if (count == k) {
                al.add(ans);
            }
        } else {
            subset(a, k, i + 1, ans + a[i] + " ", count + 1);
            subset(a, k, i + 1, ans, count);
            
        }
        
    }
    
    static void part(int b[]) {
        
        for (int i = 0; i < al.size(); i++) {
            StringTokenizer st = new StringTokenizer(al.get(i));
            int n = st.countTokens();
            int a[] = new int[n];
            for (int j = 0; j < n; j++) {
                a[j] = Integer.parseInt(st.nextToken());
            }
            if (check(a, b)) {
                maincount++;
            }
        }
        
    }
    
    static boolean check(int a[], int b[]) {
        int c[]=Arrays.copyOf(b, b.length);
        for (int i = 0; i < c.length; i++) {
            c[i] = a[i] + c[i];
        }
        System.out.println(Arrays.toString(c));
        boolean flag = true;
        for (int i = 0; i < c.length - 1; i++) {
            if (c[i] <= c[i + 1]) {
                
            } else {
                flag = false;
                break;
            }
        }
        return flag;
        
    }
    
}
