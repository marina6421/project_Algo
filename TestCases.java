public class TestCases {

    public static void main(String[] args) {

        testCase1();
        testCase2();
        testCase3();

    }

    // TEST CASE 1: 4 knights, everyone is friends with everyone
    public static void testCase1() {

        System.out.println("\nTEST CASE 1");

        int n = 4;
        boolean[][] friends = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i != j) {
                    friends[i][j] = true;
                }
            }
        }

        runTest(n, friends);
    }


    // TEST CASE 2: 8 knights, requires backtracking
    public static void testCase2() {

        System.out.println("\nTEST CASE 2");

        int n = 8;
        boolean[][] friends = new boolean[n][n];

        int[][] friendships = {
            {0, 1}, {0, 2}, {0, 4}, {0, 5}, {0, 6}, {0, 7},
            {1, 2}, {1, 3}, {1, 4}, {1, 5}, {1, 7},
            {2, 3}, {2, 4}, {2, 5}, {2, 6}, {2, 7},
            {3, 4}, {3, 5}, {3, 6},
            {4, 6}, {4, 7},
            {6, 7}
        };

        // Friendship is mutual
        for (int[] pair : friendships) {

            int a = pair[0];
            int b = pair[1];

            friends[a][b] = true;
            friends[b][a] = true;
        }

        runTest(n, friends);
    }


    // TEST CASE 3: 6 knights, each knight has 4 friends
    public static void testCase3() {

        System.out.println("\nTEST CASE 3");

        int n = 6;
        boolean[][] friends = new boolean[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i != j &&
                    (j == (i + 1) % n ||
                     j == (i + 2) % n ||
                     j == (i + 4) % n ||
                     j == (i + 5) % n)) {

                    friends[i][j] = true;
                }
            }
        }

        runTest(n, friends);
    }


    // Runs the algorithm and prints the result
    public static void runTest(int n, boolean[][] friends) {

        int[] result = KingArthurKnights.seatKnights(n, friends);

        if (result.length == 0) {

            System.out.println("No valid seating found.");

        } else {

            System.out.println("Valid seating found:");

            for (int knight : result) {
                System.out.print(knight + " ");
            }

            System.out.println();
        }
    }
}