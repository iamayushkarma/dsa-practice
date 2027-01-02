package patterns.heap;

import java.util.*;

public class TaskScheduler {
    /*
     * Problem : Task Scheduler
     * LeetCode : #621
     * Link:
     * https://leetcode.com/problems/task-scheduler/
     * Pattern : Max Heap + Cooldown Queue (Simulation)
     * Difficulty : Medium
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Simulated one time unit at a time.
     * - Count each task and put the counts in a max heap.
     * - Run the task with the most remaining copies.
     * - If copies remain, put it in a queue until its cooldown
     * ends at time + n.
     * - Move it back to the heap at that time.
     *
     * Why It Works:
     * Running the most frequent available task first spreads
     * it out and keeps idle time low.
     *
     * Optimal Approach:
     * Formula, no simulation:
     * max(tasks.length, (maxFreq - 1) * (n + 1) + maxCount)
     * maxCount = number of tasks that have maxFreq.
     * O(m) time, O(1) space.
     *
     * Example: tasks = [A,A,A,B,B,B], n = 2
     *
     * A B _ | A B _ | A B
     *
     * Result: 8
     *
     * Pattern Insight:
     * "Pick the most frequent, then wait" is the trigger for a
     * max heap plus a queue.
     *
     * Mistake I Made:
     * - Typos in the class name and compareTo, and made it
     * private
     * - Used peek() instead of poll(), causing an infinite
     * loop (TLE)
     *
     * Time Complexity: O(T log 26) = O(T) // T = total time
     * units, including idle
     * Space Complexity: O(1) // at most 26 tasks
     */

    static class Task implements Comparable<Task> {
        int frequency;
        int execuationTime;

        Task(int frequency, int execuationTime) {
            this.frequency = frequency;
            this.execuationTime = execuationTime;
        }

        @Override
        public int compareTo(Task other) {
            // Max heap
            return other.frequency - this.frequency;
        }
    }

    public static int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Task> maxHeap = new PriorityQueue<>();
        Queue<Task> queue = new LinkedList<>();
        int time = 0;

        for (char ch : tasks) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Character ch : map.keySet()) {
            int freq = map.get(ch);
            maxHeap.offer(new Task(freq, 0));
        }

        while (!queue.isEmpty() || !maxHeap.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                Task t = maxHeap.poll();
                t.frequency--;
                if (t.frequency > 0) {
                    t.execuationTime = time + n;
                    queue.offer(t);
                }
            }
            if (!queue.isEmpty() && queue.peek().execuationTime == time)
                maxHeap.offer(queue.poll());
        }

        return time;
    }

    public static void main(String[] args) {
        char[] a = { 'A', 'A', 'A', 'B', 'B', 'B' };
        System.out.println(leastInterval(a, 2)); // Expected: 8
        System.out.println(leastInterval(a, 0)); // Expected: 6

        char[] b = { 'A', 'C', 'A', 'B', 'D', 'B' };
        System.out.println(leastInterval(b, 1)); // Expected: 6
    }
}