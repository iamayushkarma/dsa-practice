package patterns.heap;

import java.util.*;

public class KthLargest {
    /*
     * Problem : Kth Largest Element in a Stream
     * LeetCode : #703
     * Link:
     * https://leetcode.com/problems/kth-largest-element-in-a-stream/
     * Pattern : Min Heap of Size K
     * Difficulty : Easy
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Keep a min heap holding only the k largest values.
     * - In the constructor, offer each number and poll when
     * the size goes above k.
     * - In add, offer val only if the heap is not full or val
     * beats the top, then trim to k.
     * - The top is the kth largest.
     *
     * Why It Works:
     * The heap holds the k largest values seen so far, so the
     * smallest of them is the kth largest.
     *
     * Example: k = 3, nums = [4,5,8,2]
     *
     * heap after constructor : {4,5,8}
     * add(3) -> {4,5,8} -> 4
     * add(5) -> {5,5,8} -> 5
     * add(10) -> {5,8,10} -> 5
     *
     * Result: 4, 5, 5
     *
     * Pattern Insight:
     * "Kth largest" with a stream is the trigger for a min
     * heap of size k.
     *
     * Mistake I Made:
     * - Did not trim the heap inside add
     * - k was not stored as a field
     * - Wrote heap.peek() instead of minHeap.peek()
     *
     * Time Complexity: O(n log k) build, O(log k) per add
     * Space Complexity: O(k)
     */

    private final PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k)
                minHeap.poll();
        }
    }

    public int add(int val) {
        if (minHeap.size() < k || minHeap.peek() < val)
            minHeap.offer(val);
        if (minHeap.size() > k)
            minHeap.poll();
        return minHeap.peek();
    }

    public static void main(String[] args) {
        KthLargest obj = new KthLargest(3, new int[] { 4, 5, 8, 2 });
        System.out.println(obj.add(3)); // Expected: 4
        System.out.println(obj.add(5)); // Expected: 5
        System.out.println(obj.add(10)); // Expected: 5
        System.out.println(obj.add(9)); // Expected: 8
        System.out.println(obj.add(4)); // Expected: 8
    }
}