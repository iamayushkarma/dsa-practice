package patterns.arrays.matrix;

import java.util.HashSet;

public class ValidSudoku {

    /**
     * Problem: Valid Sudoku
     * LeetCode Number: 36
     * Link: https://leetcode.com/problems/valid-sudoku/
     * Pattern: HashSet + Matrix Traversal
     * Difficulty: Medium
     * Date Solved: 03-Dec-2026
     *
     * Revision: [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * 1. Validate each column using a frequency array.
     * 2. Validate each row using a frequency array.
     * 3. Traverse each 3x3 box and use a HashSet to detect duplicates.
     * 4. Return false immediately when a duplicate is found.
     *
     * Optimal Approach:
     * Check every row, column, and 3x3 box once using sets or
     * boolean arrays to track digits already seen.
     *
     * Pattern Insight:
     * A Sudoku board is valid when no digit repeats within any row,
     * column, or 3x3 box. Empty cells represented by '.' are ignored.
     *
     * Mistake I Made:
     * Initially used an incorrect cell index in column validation,
     * and the box validation needed both starting row and column.
     *
     * Time Complexity: O(1) - The board is always 9x9.
     * Space Complexity: O(1) - Fixed-size frequency arrays and sets.
     */

    public static boolean isValidSudoku(char[][] board) {
        int i = 0;
        int j = 0;

        while (i < 9) {
            if (!isColValid(board, i++))
                return false;
            if (!isRowValid(board, j++))
                return false;
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                if (!isSubBoxValid(board, row, col))
                    return false;
            }
        }

        return true;
    }

    public static boolean isColValid(char[][] board, int col) {
        int[] freq = new int[10];

        for (int i = 0; i < 9; i++) {
            if (board[i][col] == '.')
                continue;

            int digit = board[i][col] - '0';
            if (freq[digit] != 0)
                return false;
            freq[digit]++;
        }

        return true;
    }

    public static boolean isRowValid(char[][] board, int row) {
        int[] freq = new int[10];

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == '.')
                continue;

            int digit = board[row][i] - '0';
            if (freq[digit] != 0)
                return false;
            freq[digit]++;
        }

        return true;
    }

    public static boolean isSubBoxValid(char[][] board, int startRow, int startCol) {
        HashSet<Character> set = new HashSet<>();

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                char ch = board[i][j];

                if (ch == '.')
                    continue;
                if (!set.add(ch))
                    return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        char[][] validBoard = {
                { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
                { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
                { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
                { '8', '.', '.', '.', '6', '.', '.', '.', '3' },
                { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
                { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
                { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
                { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
                { '.', '.', '.', '.', '8', '.', '.', '7', '9' }
        };

        assert isValidSudoku(validBoard);

        char[][] invalidBoard = {
                { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
                { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
                { '.', '9', '5', '.', '.', '.', '.', '6', '.' },
                { '8', '.', '.', '.', '6', '.', '.', '.', '3' },
                { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
                { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
                { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
                { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
                { '.', '.', '.', '.', '8', '.', '.', '7', '9' }
        };

        assert !isValidSudoku(invalidBoard);

        System.out.println("All test cases passed!");
    }
}