package patterns.heap;

import java.util.*;

public class TopKFrequentElements {
    /*
     * Problem : Top K Frequent Elements
     * LeetCode : #347
     * Link:
     * https://leetcode.com/problems/top-k-frequent-elements/
     * Pattern : Hashing + Min Heap of Size K
     * Difficulty : Medium
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Counted frequencies in a HashMap, then kept a min heap
     * of size k ordered by frequency.
     * - Offer each (element, freq) pair.
     * - If the size goes above k, poll the least frequent.
     * - Whatever remains is the answer.
     *
     * Why It Works:
     * The top of a min heap is the weakest of the current
     * candidates, so removing it leaves the k most frequent.
     *
     * Possible Improvement:
     * Bucket sort, O(n): a frequency is between 1 and n, so
     * use it as an array index and read from the high end.
     *
     * Example: nums = [1,1,1,2,2,3], k = 2
     *
     * freq : 1 -> 3, 2 -> 2, 3 -> 1
     * heap grows to 3, so the element with freq 1 is removed
     *
     * Result: [2,1] (any order is accepted)
     *
     * Pattern Insight:
     * "Top k" is the trigger for a heap. Use a MIN heap to
     * keep the k LARGEST.
     *
     * Mistake I Made:
     * - Wrote compareTo but forgot implements Comparable,
     * which throws ClassCastException at runtime
     *
     * Time Complexity: O(n + m log k) // m = distinct values
     * Space Complexity: O(m + k)
     */

    static class Number implements Comparable<Number> {
        int element;
        int freq;

        Number(int element, int freq) {
            this.element = element;
            this.freq = freq;
        }

        public int compareTo(Number that) {
            // min heap
            return this.freq - that.freq;
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Number> pqMinHeap = new PriorityQueue<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[k];
        int index = 0;

        for (int numbers : nums) {
            map.put(numbers, map.getOrDefault(numbers, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Number number = new Number(entry.getKey(), entry.getValue());
            pqMinHeap.offer(number);

            if (pqMinHeap.size() > k)
                pqMinHeap.poll();
        }

        while (!pqMinHeap.isEmpty()) {
            int el = pqMinHeap.poll().element;
            result[index++] = el;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[] { 1, 1, 1, 2, 2, 3 }, 2))); // Expected: [2, 1]
        System.out.println(Arrays.toString(topKFrequent(new int[] { 1 }, 1))); // Expected: [1]
    }
}