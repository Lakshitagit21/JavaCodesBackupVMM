/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kadane_algo;

/**
 *
 * @author lakshitasodhi
 */
public class buy_and_sell_stocks_lc121 {
    public static void main(String[] args) {
        int a[]={7,1,5,3,6,4};
        System.out.println(maxProfit(a));
    }
     public static int maxProfit(int[] a) {
        int i,max_profit=0,profit,min=a[0];

        for(i=1;i<a.length;i++){
            min=Math.min(a[i],min);
            profit=a[i]-min;
            if(profit>max_profit){
                max_profit=profit;
            }
        }
        return max_profit;
    }
    
}
