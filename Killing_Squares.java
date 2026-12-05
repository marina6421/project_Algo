 
package com.mycompany.killing_squares;

/**
 *
 * @author mm
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// backward reasoning + forward computation (bottom-up tabulation)
// Coordinates are doubled and 0-indexed:
//
// Horizontal toothpick from point (i,j) to (i,j+1):
//     (2*i, 2*j+1)
//
// Vertical toothpick from point (i,j) to (i+1,j):
//     (2*i+1, 2*j)
public class Killing_Squares {

    // Base cases Map<KeyType, ValueType>
    static final Map<Integer, List<Coordinate>> BASE = new HashMap<>();

    static {  //It runs automatically once when Java initializes the class, before using the class's static members.
        BASE.put(1, Arrays.asList( ///put() inserts a key-value pair into a Map.
            new Coordinate(0, 1)
        ));

        BASE.put(2, Arrays.asList(
            new Coordinate(0, 3), //line 0, columns 1→2	(0,1) — (0,2)
            new Coordinate(2, 1), //line 1, columns 0→1	(1,0) — (1,1)
            new Coordinate(2, 3) //line 1, columns 1→2	(1,1) — (1,2)
        ));

        BASE.put(3, Arrays.asList(
            new Coordinate(0, 3),
            new Coordinate(1 ,4),
            new Coordinate(2, 1),
            new Coordinate(2, 3),
            new Coordinate(4, 5),
            new Coordinate(5, 2)
        ));
    }


    // Construct the cells around the outer ring
    static List<Coordinate> ringCells(int k, int m) {

        List<Coordinate> cells = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            cells.add(new Coordinate(k + r, k));
        }

        for (int x = 1; x < m; x++) {
            cells.add(new Coordinate(k + m - 1, k + x));
        }

        for (int r = m - 2; r >= 0; r--) {
            cells.add(new Coordinate(k + r, k + m - 1));
        }

        for (int x = m - 2; x >= 1; x--) {
            cells.add(new Coordinate(k, k + x));
        }

        return cells;
    }


    // Find the toothpick shared by two neighboring cells
    static Coordinate sharedToothpick(Coordinate a, Coordinate b) {

        int r1 = a.row;
        int c1 = a.col;

        int r2 = b.row;
        int c2 = b.col;

        if (r1 == r2) {
            // Side-by-side cells share a vertical toothpick
            return new Coordinate(
                2 * r1 + 1,
                2 * Math.max(c1, c2)
            );
        }

        // Stacked cells share a horizontal toothpick
        return new Coordinate(
            2 * Math.max(r1, r2),
            2 * c1 + 1
        );
    }


    // Calculate the removals needed for the outer frame
    static List<Coordinate> frameRemovals(int k, int m) {

        List<Coordinate> ring = ringCells(k, m);

        List<Coordinate> out = new ArrayList<>();

        for (int i = 0; i <= ring.size() - 4; i += 2) {

            out.add(
                sharedToothpick(ring.get(i), ring.get(i + 1))
            );
        }

        // Special removal: second horizontal toothpick
        // on the upper side of the board
        out.add(new Coordinate(2 * k, 2 * k + 3));

        return out;
    }


    // Main DP function (returns all tables)
    static Result breakAllSquaresCode(int n) {

        if (n < 1) {
            throw new IllegalArgumentException(
                "n must be a positive integer"
            );
        }

        // 1. Initialize DP tables
        int size = Math.max(n, 3) + 1;

        int[] dp = new int[size];

        List<List<Coordinate>> solution = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            solution.add(new ArrayList<>());
        }


        // 2. Base cases
        for (int m = 1; m <= Math.min(n, 3); m++) {

            dp[m] = BASE.get(m).size();

            solution.set(
                m,
                new ArrayList<>(BASE.get(m))
            );
        }


        // 3. Fill DP tables bottom-up
        for (int m = 4; m <= n; m++) {

            // Calculate minimum number of removals
            dp[m] = dp[m - 2] + 2 * m - 2;

            // Construct the actual solution
            List<Coordinate> currentSolution = new ArrayList<>();

            // Copy the smaller solution into the inner board
            for (Coordinate point : solution.get(m - 2)) {

                currentSolution.add(
                    new Coordinate(
                        point.row + 2,
                        point.col + 2
                    )
                );
            }

            // Add removals from the outer frame
            List<Coordinate> frame = frameRemovals(0, m);

            currentSolution.addAll(frame);

            solution.set(m, currentSolution);

            // Check count consistency
            if (currentSolution.size() != dp[m]) {
                throw new IllegalStateException(
                    "DP count and solution do not match"
                );
            }
        }


        // 4. Return the solution and DP tables
        List<Coordinate> removedToothpicks = solution.get(n);

        return new Result(
            removedToothpicks,
            dp,
            solution
        );
    }


    // Returns only the final list of removed toothpicks
    static List<Coordinate> breakAllSquares(int n) {

        Result result = breakAllSquaresCode(n);

        return result.removedToothpicks;
    }

}
