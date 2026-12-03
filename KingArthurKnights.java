import java.util.*;

public class KingArthurKnights {

    static HashSet<String> failedStates = new HashSet<>(); // to store dead-end states for memoization

    public static int[] seatKnights(int n, boolean[][] friends) {

        boolean[] isSeated = new boolean[n];

        ArrayList<Integer> seating = new ArrayList<>();

        // Fix knight 0 as the first knight
        isSeated[0] = true;
        seating.add(0);

        failedStates.clear();

        boolean result = solve(n, friends, isSeated, seating, 0);

        if (!result)
            return new int[0]; // no valid seating arrangement found

        // Convert seating to an array (1-based numbering)
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            answer[i] = seating.get(i) + 1;
        }

        return answer;
    }

    public static boolean solve(
            int n,
            boolean[][] friends,
            boolean[] isSeated,
            ArrayList<Integer> seating,
            int lastKnight) {

        // Base case: all knights are seated
        if (seating.size() == n) {

            // Check if the last knight is friends with the first
            return friends[lastKnight][seating.get(0)];
        }

        // Create a representation of the current DP state
        StringBuilder sb = new StringBuilder();

        for (boolean seated : isSeated) {
            sb.append(seated ? '1' : '0');
        }

        String state = sb.toString() + "_" + lastKnight;

        // Reuse previously calculated result
        if (failedStates.contains(state))
            return false;

        // Try all possible next knights
        for (int i = 0; i < n; i++) {

            // Skip already seated knights
            if (isSeated[i])
                continue;

            // Check friendship with the last knight
            if (friends[lastKnight][i]) {

                // Seat the knight
                isSeated[i] = true;
                seating.add(i);

                // Continue recursively
                if (solve(n, friends, isSeated, seating, i))
                    return true;

                // Backtrack if this choice failed
                isSeated[i] = false;
                seating.remove(seating.size() - 1);
                
            }
        }

        // Remember that this state cannot produce a solution
        failedStates.add(state);

        return false;
    }

}