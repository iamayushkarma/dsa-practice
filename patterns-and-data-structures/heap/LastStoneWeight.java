package patterns.heap;

import java.util.*;

public class LastStoneWeight {
    /*
     * Problem : Last Stone Weight
     * LeetCode : #1046
     * Link:
     * https://leetcode.com/problems/last-stone-weight/
     * Pattern : Max Heap (Simulation)
     * Difficulty : Easy
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Put all stones in a max heap and always smashed the two
     * heaviest. My first version looped until size was 1, which
     * failed when no stones were left.
     *
     * Optimal Approach:
     * Max heap using Collections.reverseOrder().
     * - While there are at least two stones, poll both.
     * - If they differ, offer the difference.
     * - Return 0 if the heap is empty, otherwise the top.
     *
     * Why It Works:
     * The heap always gives the current two heaviest stones,
     * including newly made ones.
     *
     * Example: stones = [2,7,4,1,8,1]
     *
     * 8,7 -> 1 4,2 -> 2 2,1 -> 1 1,1 -> gone
     *
     * Result: 1
     *
     * Pattern Insight:
     * "Repeatedly take the largest, then put something back"
     * is the trigger for a max heap.
     *
     * Mistake I Made:
     * - Used size() != 1, so [2,2] threw NullPointerException
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */

    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones)
            maxHeap.offer(stone);

        // need two stones to smash
        while (maxHeap.size() > 1) {
            int heaviest = maxHeap.poll();
            int secondHeaviest = maxHeap.poll();

            if (heaviest != secondHeaviest)
                maxHeap.offer(heaviest - secondHeaviest);
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }

    public static void main(String[] args) {
        System.out.println(lastStoneWeight(new int[] { 2, 7, 4, 1, 8, 1 })); // Expected: 1
        System.out.println(lastStoneWeight(new int[] { 2, 2 })); // Expected: 0
        System.out.println(lastStoneWeight(new int[] { 1 })); // Expected: 1
    }
}