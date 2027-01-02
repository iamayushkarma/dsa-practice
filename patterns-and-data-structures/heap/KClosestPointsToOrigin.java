package patterns.heap;

import java.util.*;

public class KClosestPointsToOrigin {
    /*
     * Problem : K Closest Points to Origin
     * LeetCode : #973
     * Link:
     * https://leetcode.com/problems/k-closest-points-to-origin/
     * Pattern : Max Heap of Size K
     * Difficulty : Medium
     * Date Solved: 31-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Stored every point and its distance in a HashMap, then
     * pushed all entries into a max heap of size k.
     * It worked after fixing the distance, but did extra work.
     *
     * Optimal Approach:
     * Keep a max heap of the k closest points seen so far.
     * - Use x*x + y*y as the distance.
     * - Add a point if the heap has fewer than k items, or it
     * is closer than the farthest one (the top).
     * - If the size goes above k, poll the farthest.
     * Quickselect can do O(n) on average.
     *
     * Why It Works:
     * The top of the max heap is the worst of the current
     * candidates. Square root keeps the order, so comparing
     * squared distances gives the same answer.
     *
     * Example: points = [[-5,4],[-6,-5],[4,6]], k = 2
     *
     * squared distances: 41, 61, 52
     * heap: {41}, {61,41}, then 52 < 61 -> {52,41}
     *
     * Result: [[4,6],[-5,4]] (any order is accepted)
     *
     * Pattern Insight:
     * "K closest" is the trigger for a heap. Use a MAX heap
     * to keep the k SMALLEST.
     *
     * Mistake I Made:
     * - Cast Math.sqrt to int, so different distances looked
     * equal
     * - Used a HashMap that was not needed
     *
     * Time Complexity: O(n log k)
     * Space Complexity: O(k)
     */

    static class Pair implements Comparable<Pair> {
        int[] points;
        int distance;

        Pair(int[] points, int distance) {
            this.points = points;
            this.distance = distance;
        }

        @Override
        public int compareTo(Pair that) {
            // max heap
            return that.distance - this.distance;
        }
    }

    public static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>();
        int[][] result = new int[k][];
        int index = 0;

        for (int[] point : points) {
            // Distance from origin (0, 0) is √(x² + y²).
            // We only compare distances, so skip the √ and use x² + y²:
            // the order stays the same and no decimals are lost.
            int distance = point[0] * point[0] + point[1] * point[1];

            if (maxHeap.size() < k || distance < maxHeap.peek().distance) {
                maxHeap.offer(new Pair(point, distance));
                if (maxHeap.size() > k)
                    maxHeap.poll();
            }
        }

        while (!maxHeap.isEmpty()) {
            int[] point = maxHeap.poll().points;
            result[index++] = point;
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] a = { { -5, 4 }, { -6, -5 }, { 4, 6 } };
        System.out.println(Arrays.deepToString(kClosest(a, 2))); // Expected: [[4, 6], [-5, 4]]

        int[][] b = { { 1, 3 }, { -2, 2 } };
        System.out.println(Arrays.deepToString(kClosest(b, 1))); // Expected: [[-2, 2]]
    }
}