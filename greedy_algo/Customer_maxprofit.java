/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

import java.util.*;


/**
 *
 * @author lakshitasodhi
 */
public class Customer_maxprofit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int n = sc.nextInt();
        int time[] = new int[n];
        int val[] = new int[n];
        for (int i = 0; i < n; i++) {
            time[i] = sc.nextInt();
            val[i] = sc.nextInt();

        }
        System.out.println(maxprofit(T, time, val, n));

    }

    static int maxprofit(int T, int time[], int val[], int n) {
         ArrayList<Customer> al=new ArrayList<>();
        for(int i=0;i<=n-1;i++){
            al.add(new Customer(time[i],val[i]));
        }
        //Arrange elements with higher value per gram
        Collections.sort(al);
        System.out.println(al);
        
       int sum=0;
        //now based on ratio find 
        for(Customer customer: al){
            
           
            //can pick full item
            if(T-customer.time>=0){
                sum=sum+(int) customer.val;
                T=T-(int)customer.time;
                if(T==0){
                    break;
                }
            }
            
            else{
                //skip and try next customer since time is less
                
            }
        }
        return sum;
    }

    static class Customer implements Comparable<Customer> {

        double time;
        double val;
        double ratio;

        public Customer(double time, double val) {
            this.time = time;
            this.val = val;
            ratio = val / time;
        }

        @Override
        public int compareTo(Customer o) {
            if (o.ratio - this.ratio > 0) {
                return 1;
            } else if (o.ratio - this.ratio < 0) {
                return -1;
            } else {
                return 0;
            }

        }
         @Override
        public String toString() {
            return "("+this.val+","+this.time+": "+this.ratio+")";
        }

    }

}
