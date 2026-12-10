package com.mycompany.alg_task;

import java.util.Arrays;

public class Alg_task {

    public static void main(String[] args) {
// Test 1: n=4, 2 heads (even) -> impossible
         Result r1 = removeCoins(4, "HTTH".toCharArray());
        System.out.println("\nTest 1 Possible: " + r1.possible);
        System.out.println("Test 1 Flips: " + Arrays.toString(r1.flips));

        // Test 2: n=3, 1 head (odd) -> possible
        Result r2 = removeCoins(3, "THT".toCharArray());
        System.out.println("\nTest 2 Possible: " + r2.possible);
        System.out.println("Test 2 Flips: " + Arrays.toString(r2.flips));

        // Test 3: n=4, 1 head (odd, pure backward cascade) -> possible
        Result r3 = removeCoins(4, "TTTH".toCharArray());
        System.out.println("\nTest 3 Possible: " + r3.possible);
        System.out.println("Test 3 Flips: " + Arrays.toString(r3.flips));

        // Test 4: n=5, all heads (5, odd) -> possible
        Result r4 = removeCoins(5, "HHHHH".toCharArray());
        System.out.println("\nTest 4 Possible: " + r4.possible);
        System.out.println("Test 4 Flips: " + Arrays.toString(r4.flips));

        // Test 5: n=6, mixed cluster (3 heads, odd) -> possible
        Result r5 = removeCoins(6, "HTTHHT".toCharArray());
        System.out.println("\nTest 5 Possible: " + r5.possible);
        System.out.println("Test 5 Flips: " + Arrays.toString(r5.flips));

        // Test 6: n=15, alternating starting with H (8 heads, even) -> impossible
        Result r6 = removeCoins(15, "HTHTHTHTHTHTHTH".toCharArray());
        System.out.println("\nTest 6 Possible: " + r6.possible);
        System.out.println("Test 6 Flips: " + Arrays.toString(r6.flips));

        // Test 7: n=15, alternating starting with T (7 heads, odd) -> possible
        Result r7 = removeCoins(15, "THTHTHTHTHTHTHT".toCharArray());
        System.out.println("\nTest 7 Possible: " + r7.possible);
        System.out.println("Test 7 Flips: " + Arrays.toString(r7.flips));

        // Test 8: n=8, 7 heads (odd) -> possible
        Result r8 = removeCoins(8, "HHHTHHHH".toCharArray());
        System.out.println("\nTest 8 Possible: " + r8.possible);
        System.out.println("Test 8 Flips: " + Arrays.toString(r8.flips));

    }

    public static Result removeCoins(int n, char[] coins) {
        Result r = new Result(false, new int[]{});

        // Check if the count of H is odd
        int h_count = 0;
        for (int i = 0; i < n; i++) {
            if (coins[i] == 'H') {
                h_count++;
            }
        }
        if ((h_count % 2) == 0) {
            return r;
        }

        r.flips = new int[n];
        r.possible = true;
        int idx = 0;

        for (int start = 0; start < n; start++) {
            int curr = start;
            while (curr < n) {
                //find the leftmost H (greedy step)
                if (coins[curr] == 'T') {
                    curr++;
                } else {
                    break;
                }
            }

            if (curr < n && coins[curr] == 'H') {
                coins[curr] = 'G';
                r.flips[idx++] = curr;

                // Flip immediate right neighbor if present
                if ((curr + 1) < n) {
                    coins[curr + 1] = (coins[curr + 1] == 'H') ? 'T' : 'H';
                }

                // Cascade backward to clear the T's from curr - 1 down to start
                for (int m = curr - 1; m >= start; m--) {
                    coins[m] = 'G';
                    r.flips[idx++] = m;
                }

                // Jump start to curr so the loop's start++ moves it to curr + 1
                start = curr;
            }
        }

        return r;
    }
}

