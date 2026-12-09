package patterns.sorting;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Pancake Sorting
 * LeetCode #: 969
 * Link: https://leetcode.com/problems/pancake-sorting/
 * Pattern: Place Largest at End (Selection Sort with Prefix Reversals)
 * Difficulty: Medium
 * Date Solved: 09-Dec-2026
 *
 * Revision:
 * [ ] Day 3
 * [ ] Day 7
 * [ ] Day 14
 *
 * My Approach:
 * - arr is a permutation of 1..n, so the value that belongs at the end of
 * the unsorted part of size end is exactly end. No max scan is needed.
 * - Keep end = size of the unsorted prefix, starting at n.
 * - While end != 1:
 * - Find idx, the index of value end in arr.
 * - Flip arr[0..idx] to bring the value to the front.
 * - Flip arr[0..end-1] to send it to its final position.
 * - Record both flip sizes: idx + 1 and end.
 * - end-- (the tail is now sorted and never touched again).
 * - Return the list of flip sizes.
 *
 * Why It Works:
 * - After the two flips, value end sits at index end-1, its final place.
 * - Later flips only touch the prefix arr[0..end-2], so the sorted tail
 * stays intact.
 * - Each pass fixes one element, so at most 2 flips per pass, about 2n total,
 * which is within the 10 * n limit.
 * - A flip of size k is recorded as a count (1-indexed), while reverse()
 * takes inclusive indices, hence idx + 1 and end - 1.
 *
 * Pattern Insight:
 * - Same idea as selection sort: fix the largest element at the end, then
 * shrink the problem by one.
 * - A permutation of 1..n lets you look up a value instead of searching for
 * a max.
 * - Using a pos[] map can skip the scan, but reversals keep it O(n^2).
 *
 * Mistake I Made:
 * - Used reverse(arr, 0, end) with end = n, which is out of bounds because
 * reverse takes an inclusive last index. Needs end - 1.
 * - Recorded only one flip per pass. Each pass has two flips, so both
 * idx + 1 and end must be added to res.
 * - Possible optimisation: skip both flips if idx == end - 1, and skip the
 * first flip if idx == 0.
 * - findMax actually looks up a value, so findValue is a clearer name.
 *
 * Time Complexity:
 * - n passes, each with an O(n) lookup and two O(n) reversals: O(n^2).
 * - n <= 100, so this is fine.
 *
 * Space Complexity:
 * - O(1) auxiliary, excluding the output list (up to 2n entries).
 */

class PancakeSorting {

    public List<Integer> pancakeSort(int[] arr) {
        int n = arr.length;
        List<Integer> res = new ArrayList<>();

        int end = n;

        while (end != 1) {
            int idx = findMax(arr, end);
            reverse(arr, 0, idx);
            reverse(arr, 0, end - 1);
            res.add(idx + 1);
            res.add(end);
            end--;
        }
        return res;
    }

    public void reverse(int[] arr, int st, int end) {
        int i = st, j = end;

        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public int findMax(int[] arr, int idx) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == idx)
                return i;
        }
        return -1;
    }
}