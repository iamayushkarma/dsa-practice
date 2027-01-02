package patterns.greedy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CarFleet {

    /**
     * Problem: Car Fleet
     * LeetCode Number: 853
     * Link: https://leetcode.com/problems/car-fleet/
     * Pattern: Sorting + Greedy
     * Difficulty: Medium
     * Date Solved: 02-Dec-2026
     *
     * Revision: [ ] Day3 [ ] Day7 [ ] Day14
     *
     * My Approach:
     * 1. Store each car's speed using its position as the key.
     * 2. Sort positions in ascending order.
     * 3. Traverse from the car closest to the target toward the start.
     * 4. Calculate each car's time to reach the target.
     * 5. If the current car takes longer than the fleet ahead,
     * it forms a new fleet.
     *
     * Optimal Approach:
     * Sort cars by position and traverse from right to left,
     * tracking the arrival time of the fleet ahead.
     *
     * Pattern Insight:
     * A car behind joins the fleet ahead if it reaches the target
     * in the same or less time. Only a car with a strictly greater
     * arrival time forms a new fleet.
     *
     * Mistake I Made:
     * Integer division truncated fractional travel times.
     * Arrival times must be calculated using double.
     *
     * Time Complexity: O(n log n) - Sorting positions.
     * Space Complexity: O(n) - Map storing car speeds.
     */

    public static int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(position[i], speed[i]);
        }

        Arrays.sort(position);

        int fleet = 0;
        double prev = 0;

        for (int i = n - 1; i >= 0; i--) {
            int car = position[i];
            int spd = map.get(car);

            double curr = (double) (target - car) / spd;

            if (curr > prev) {
                fleet++;
                prev = curr;
            }
        }

        return fleet;
    }

    public static void main(String[] args) {
        assert carFleet(
                12,
                new int[] { 10, 8, 0, 5, 3 },
                new int[] { 2, 4, 1, 1, 3 }) == 3;

        assert carFleet(
                10,
                new int[] { 3 },
                new int[] { 3 }) == 1;

        assert carFleet(
                100,
                new int[] { 0, 2, 4 },
                new int[] { 4, 2, 1 }) == 1;

        System.out.println("All test cases passed!");
    }
}