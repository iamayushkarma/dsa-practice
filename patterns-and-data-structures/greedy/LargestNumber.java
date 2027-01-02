package patterns.greedy;

import java.util.Arrays;

public class LargestNumber {

    /*
     * Problem : Largest Number
     * LeetCode : #179
     * Link: https://leetcode.com/problems/largest-number/
     * Pattern : Custom Sorting / Greedy
     * Difficulty : Medium
     * Date Solved: 06-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * Convert each number to a string, then sort the strings using a custom
     * comparator. For two strings a and b, compare (b + a) with (a + b)
     * so the order produces the largest possible concatenated number.
     * Join the sorted strings and return the result.
     *
     * Why It Works:
     * For any two numbers represented by strings a and b, placing a before b
     * is better exactly when (a + b) is lexicographically greater than (b + a).
     * The comparator enforces this ordering for the array.
     *
     * Pattern Insight:
     * When the goal is to form the largest concatenated value, comparing the
     * individual numbers is insufficient. Compare the two possible
     * concatenations instead.
     *
     * Mistake I Made:
     * Remember to handle the all-zero case. Otherwise, an input such as
     * [0, 0] would produce "00" instead of "0".
     *
     * Time Complexity: O(n log n * m), where m is the maximum number of digits
     * in a number, due to string concatenation and comparison.
     * Space Complexity: O(n * m), for the string array and concatenated result.
     */

    public String largestNumber(int[] nums) {
        String[] arr = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        int n = arr.length;

        Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));

        // Handle leading zeros
        if (arr[0].equals("0")) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();

        for (String ch : arr) {
            sb.append(ch);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        LargestNumber solution = new LargestNumber();

        int[] nums = { 3, 30, 34, 5, 9 };

        System.out.println(solution.largestNumber(nums)); // 9534330
    }
}