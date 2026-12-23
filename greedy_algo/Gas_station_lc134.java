/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

import java.util.Arrays;

/**
 *
 * @author lakshitasodhi
 */
public class Gas_station_lc134 {
    public static void main(String[] args) {
        int gas[] = {1,2,3,4,5}, cost[] = {3,4,5,1,2};
        System.out.println(canCompleteCircuit(gas, cost));
    }
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalgas = 0, totalcost = 0;
        totalgas = Arrays.stream(gas).sum();
        totalcost = Arrays.stream(cost).sum();

        // if total gas<total cost not possible
        if (totalgas < totalcost) {
            return -1;
        } else {
            // yes it can complete find start

            int start = 0, current_gas = 0;
            // try to reach last element

            for (int i = 0; i <= gas.length - 1; i++) {
                current_gas = current_gas + gas[i] - cost[i];
                // circuit breaks ,current_gas -ve ..try next station

                if (current_gas < 0) {
                    start = i + 1;
                    current_gas = 0;
                }
            }

            // afater reaching last element if current_gas>=0 we are able to raech from
            // start point to last element..it will also be able to complete the circle,
            // since we already know that totalgas >=total_cost
            return start;
        }
    }
    
}
