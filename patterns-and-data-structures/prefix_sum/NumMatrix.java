package patterns.prefix_sum;

public class NumMatrix {
    /*
     * Problem : Range Sum Query 2D - Immutable
     * LeetCode : #304
     * Link:
     * https://leetcode.com/problems/range-sum-query-2d-immutable/
     * Pattern : 2D Prefix Sum
     * Difficulty : Medium
     * Date Solved: 06-Dec-2026
     * Revision : [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * - Store the input matrix as an instance variable
     * - Convert the matrix into a 2D prefix-sum matrix
     * - First, accumulate values vertically
     * - Then, accumulate values horizontally
     * - Use the prefix-sum matrix to calculate each queried region
     *
     * Why It Works:
     * Each matrix[i][j] stores the sum of all elements in the
     * rectangle from (0, 0) to (i, j).
     *
     * To get a region's sum, subtract the area above it and the
     * area to its left. The overlapping area is added back because
     * it was subtracted twice.
     *
     * Pattern Insight:
     * A 2D prefix sum allows rectangle-sum queries to be answered
     * in O(1) time after O(m * n) preprocessing.
     *
     * Mistake I Made:
     * - Initially, prefixSum() was not called in the constructor,
     * so sumRegion() used the original matrix.
     * - The input matrix is modified in place because the instance
     * variable references the same array passed to the constructor.
     *
     * Time Complexity:
     * Constructor / Prefix Sum: O(m * n)
     * sumRegion(): O(1)
     *
     * Space Complexity: O(1) extra space
     * (The prefix sums are stored in the input matrix.)
     */

    int[][] matrix;

    public NumMatrix(int[][] matrix) {
        this.matrix = matrix;
        prefixSum();
    }

    public void prefixSum() {
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] += matrix[i - 1][j];
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                matrix[i][j] += matrix[i][j - 1];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int total = matrix[row2][col2];

        if (col1 > 0) {
            total -= matrix[row2][col1 - 1];
        }

        if (row1 > 0) {
            total -= matrix[row1 - 1][col2];
        }

        if (row1 > 0 && col1 > 0) {
            total += matrix[row1 - 1][col1 - 1];
        }

        return total;
    }

    public static void main(String[] args) {
        int[][] values = {
                { 3, 0, 1, 4, 2 },
                { 5, 6, 3, 2, 1 },
                { 1, 2, 0, 1, 5 },
                { 4, 1, 0, 1, 7 },
                { 1, 0, 3, 0, 5 }
        };

        NumMatrix obj = new NumMatrix(values);

        System.out.println(obj.sumRegion(2, 1, 4, 3)); // 8
        System.out.println(obj.sumRegion(1, 1, 2, 2)); // 11
        System.out.println(obj.sumRegion(1, 2, 2, 4)); // 12
    }
}