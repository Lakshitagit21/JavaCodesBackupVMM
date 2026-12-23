/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author lakshitasodhi
 */
/*
    Nikunj and Donuts

    Nikunj loves donuts, but he also likes to stay fit. 
    He eats n donuts in one sitting, and each donut has a calorie count, ci.
    
    After eating a donut with k calories, he must walk at least 2^j x k(where j is the number donuts he has already eaten) miles 
    to maintain his weight.
    
    Given the individual calorie counts for each of the n donuts, 
    find and print a long integer denoting the minimum number of miles Nikunj 
    must walk to maintain his weight.
    Note that he can eat the donuts in any order.

    Input
    The first line contains an integer, n, denoting the number of donuts. 
    The second line contains n space-separated integers 
    describing the respective calorie counts of each donut I, i.e ci.
    
    Output
    Print a long integer denoting the minimum number of miles Nikunj must walk to maintain his weight.
    
    Constraints
    1 ≤ n ≤ 40
    1 ≤ ci ≤ 1000

    Sample Input
    3
    1 3 2
    Sample Output
    11
*/

public class Nikunj_and_donuts {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.println(mindis(a));
    }
    static int mindis(int a[]){
        Integer b[]=new Integer[a.length];
        for(int i=0;i<a.length;i++){
            b[i]=a[i];
        }
        Arrays.sort(b,(o1,o2)->{return o2-o1;});
        int sum=0;
        for(int j=0;j<b.length;j++){
            int k=b[j];
            sum=sum+(int)(Math.pow(2, j)*k);
        }
        return sum;
    }
    
}
