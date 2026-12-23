/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greedy_algo;

import java.util.*;

public class Activity_selection {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int start[] = new int[n];
        int end[] = new int[n];
        for (int i = 0; i < start.length; i++) {
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();

        }
        System.out.println(countJobs(start, end, n));

    }

    public static int countJobs(int start[], int end[], int n) {
        ArrayList<Job> al = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            al.add(new Job(start[i], end[i]));

            //start jobs based on end time in asc order
            Collections.sort(al);

        }

        int max_end = 0;
        int count = 0;

        for (Job job : al) {
            //non overlapping include
            if (job.start >= max_end) {
                System.out.println("Job(" + job.start + "," + job.end + ")");
                max_end = job.end;
                count++;
            } else {
                // // Overlapping, Skip

            }
        }
        return count;
    }

    static class Job implements Comparable<Job> {

        int start;
        int end;

        public Job(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Job o) {
            return this.end - o.end;
        }

    }
}
