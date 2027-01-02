package patterns.heap;

import java.util.*;

public class SingleThreadedCPU {
    /*
     * Problem : Single-Threaded CPU
     * LeetCode : #1834
     * Link:
     * https://leetcode.com/problems/single-threaded-cpu/
     * Pattern : Sorting + Min Heap (Simulation)
     * Difficulty : Medium
     * Date Solved: 02-Jan-2027
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Sort tasks by arrival time, keeping original indexes.
     * Keep the waiting tasks in a min heap ordered by
     * processing time, then index.
     * - If the heap has tasks, run the top one, then add every
     * task that has arrived by the new time.
     * - If the heap is empty, add the next task.
     * - After all are added, drain the heap into the result.
     *
     * Why It Works:
     * The heap holds the tasks the CPU can choose from, so the
     * top is always the one the rules pick next.
     *
     * Example: tasks = [[1,2],[2,4],[3,2],[4,1]]
     *
     * t=1 run task 0 (ends 3) add tasks 1, 2
     * t=3 run task 2 (ends 5) add task 3
     * t=5 run task 3 (ends 6)
     * t=6 run task 1
     *
     * Result: [0,2,3,1]
     *
     * Pattern Insight:
     * "Items arrive over time, pick the best available one" is
     * the trigger for sorting plus a heap.
     *
     * Mistake I Made:
     * - Did not sort by arrival time or break ties by index
     * - Misspelled a constructor parameter, so processingTime
     * stayed 0
     * - Passed constructor arguments in the wrong order
     * - Used min instead of max when moving time
     * - Used int for time, which can overflow
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */

    static class Task implements Comparable<Task> {
        int index;
        int enqueueTime;
        int processingTime;

        public Task(int index, int enqueueTime, int processingTime) {
            this.index = index;
            this.enqueueTime = enqueueTime;
            this.processingTime = processingTime;
        }

        public int compareTo(Task nextTask) {
            return this.processingTime == nextTask.processingTime ? this.index - nextTask.index
                    : this.processingTime - nextTask.processingTime;
        }
    }

    public static int[] getOrder(int[][] tasks) {
        PriorityQueue<Task> minHeap = new PriorityQueue<>();

        int n = tasks.length;
        Task[] t = new Task[n];
        int[] result = new int[n];
        int index = 0;
        int resIndex = 0;
        long time = 0;

        for (int i = 0; i < n; i++) {
            t[i] = new Task(i, tasks[i][0], tasks[i][1]);
        }

        Arrays.sort(t, (a, b) -> a.enqueueTime == b.enqueueTime ? a.processingTime - b.processingTime
                : a.enqueueTime - b.enqueueTime);

        while (index < n) {
            if (minHeap.size() > 0) {
                Task task = minHeap.poll();
                time = Math.max(time, task.enqueueTime) + task.processingTime;
                result[resIndex++] = task.index;

                while (index < n && t[index].enqueueTime <= time) {
                    minHeap.offer(t[index++]);
                }
            } else
                minHeap.offer(t[index++]);
        }

        while (!minHeap.isEmpty()) {
            Task task = minHeap.poll();
            result[resIndex++] = task.index;
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] a = { { 1, 2 }, { 2, 4 }, { 3, 2 }, { 4, 1 } };
        System.out.println(Arrays.toString(getOrder(a))); // Expected: [0, 2, 3, 1]

        int[][] b = { { 7, 10 }, { 7, 12 }, { 7, 5 }, { 7, 4 }, { 7, 2 } };
        System.out.println(Arrays.toString(getOrder(b))); // Expected: [4, 3, 2, 0, 1]
    }
}