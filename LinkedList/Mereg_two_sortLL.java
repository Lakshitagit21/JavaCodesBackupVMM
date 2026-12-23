package LinkedList;

public class Mereg_two_sortLL {

    public static void main(String[] args) {
        MyLinkedList ll = new MyLinkedList();
ll.add(5);
        ll.add(20);
        ll.add(25);
        ll.add(70);

        ll.add(80);
        MyLinkedList ll2 = new MyLinkedList();
        ll2.add(10);
        ll2.add(50);
        ll2.add(60);

        printList(ll.start);
        printList(ll2.start);
        printList(mergesort(ll.start, ll2.start));
    }

    static void printList(Node start) {

        System.out.print("start --> ");

        Node t = start;
        while (t != null) {
            System.out.print(t.val + " --> ");
            t = t.next;
        }
        System.out.println("X");
    }

    static Node mergesort(Node start1, Node start2) {
        int m = size(start1);
        int n = size(start2);
        Node start3 = null;
        int i = 0;
        int j = 0;

        Node t1 = start1;
        Node t2 = start2;
        
         if(start1==null){
            return start2;
        }
        if(start2==null){
            return start1;
        }
        while (true) {
            if (t1.val < t2.val) {
                //add(start3,t1.val);
                if (start3 == null) {
                    //add as first
                    Node nd = new Node(t1.val);
                    start3 = nd;
                }else{
                 add(start3,t1.val);
                }
                i++;
                t1 = t1.next;
                
                if (i == m) {
                    while (j < n) {
                        add(start3, t2.val);
                        t2 = t2.next;
                        j++;
                    }
                    break;
                }
            } else {
                // add(start3,t2.val);
                if (start3 == null) {
                    //add as first
                    Node nd = new Node(t2.val);
                    start3 = nd;
                }else{
                 add(start3,t2.val);
                }
                j++;
                t2 = t2.next;
                if (j == n) {
                    while (i < m) {
                        add(start3, t1.val);
                        t1 = t1.next;
                        i++;
                    }
                    break;
                }
            }
        }

        return start3;
    }

    static void add(Node start, int val) {

        if (start == null) {
            //add as first
            Node nd = new Node(val);
            start = nd;
        } else {
            Node t = start;
            while (t.next != null) {
                t = t.next;
            }
            Node nd = new Node(val);
            t.next = nd;
        }
    }

    static int size(Node start) {
        int i = 0;
        Node t = start;
        while (t != null) {
            t = t.next;
            i++;
        }
        return i;
    }
}
//package extras;
//
//import java.util.Arrays;
//
//public class Merge_Two_Sorted_Arrays 
//{
//    public static void main(String[] args) 
//    {
//       int a[] = { 2,5,10,12,17 };
//       int b[] = { 1,3,8,11,20,25,28 };
//       
//       int c[] =mergeSorted(a, b);
//       
//        System.out.println(Arrays.toString(c));
//       
//    }
//    
//    static int[] mergeSorted(int a[], int b[])
//    {
//        int m = a.length;
//        int n = b.length;
//        
//        int c[] = new int[m+n];
//        
//        int i,j,k;
//        
//        i=0;
//        j=0;
//        k=0;
//        
//        while(true)
//        {
//            if(a[i]<b[j])
//            {
//                c[k++] = a[i++];
//                
//                if(i==m)   // 1st array ends, copy remaining from 2nd
//                {
//                    // start from current j and try to reach n-1
//                    for(j=j ; j<=n-1; j++)
//                    {
//                        c[k++] = b[j];
//                    }
//                    
//                    break;
//                }
//            }
//            else
//            {
//                c[k++] = b[j++];
//                
//                if(j==n)    // 2nd array ends, copy remaing from 1st
//                {
//                    for(i=i; i<=m-1; i++)
//                    {
//                        c[k++] = a[i];
//                    }
//                    
//                    break;
//                }
//            }
//        }
//        
//        return c;
//    }
//    
//}
