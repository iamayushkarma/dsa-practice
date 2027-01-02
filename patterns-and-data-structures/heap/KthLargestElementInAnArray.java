package patterns.heap;

import java.util.PriorityQueue;

public class KthLargestElementInAnArray {
    /*
     * Problem : Kth Largest Element in an Array
     * LeetCode : #215
     * Link:
     * https://leetcode.com/problems/kth-largest-element-in-an-array/
     * Pattern : Min Heap (Top K Elements)
     * Difficulty : Medium
     * Date Solved: 29-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Maintain a Min Heap of size k.
     * - Insert every element into the heap.
     * - If heap size exceeds k, remove the smallest element.
     * - After processing all elements, the heap contains
     * the k largest elements.
     * - The root (minimum element) is the kth largest element.
     *
     * Why It Works:
     * The heap always retains the k largest elements
     * processed so far.
     *
     * Whenever its size exceeds k, removing the smallest
     * element ensures that only the k largest elements remain.
     *
     * At the end, the smallest among those k elements
     * is exactly the kth largest element.
     *
     * Example:
     * nums = [3,2,1,5,6,4], k = 2
     *
     * Heap progression:
     * [3]
     * [2,3]
     * [3,2] -> remove 1
     * [3,5] -> remove 2
     * [5,6] -> remove 3
     * [5,6] -> remove 4
     *
     * Result: 5
     *
     * Pattern Insight:
     * When finding the kth largest element, maintain
     * a Min Heap of size k.
     *
     * When finding the kth smallest element, maintain
     * a Max Heap of size k.
     *
     * Mistake I Made:
     * -
     *
     * Time Complexity: O(n log k)
     * Space Complexity: O(k)
     */

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] nums = { 3, 2, 1, 5, 6, 4 };
        int k = 2;

        System.out.println(findKthLargest(nums, k));
        // Expected: 5
    }
}