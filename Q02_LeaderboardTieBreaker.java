import java.util.Arrays;
import java.util.Comparator;


public class Q02_LeaderboardTieBreaker {

    public static void rankPlayers(String[] players, int[] scores) {
        if (players == null || scores == null || players.length != scores.length) {
            throw new IllegalArgumentException("players and scores must be non-null and of equal length");
        }

        Integer[] indices = new Integer[players.length];
        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Comparator<Integer> leaderboardOrder = (i, j) -> {
            int scoreCmp = Integer.compare(scores[j], scores[i]); e
            if (scoreCmp != 0) {
                return scoreCmp;
            }
            return players[i].compareToIgnoreCase(players[j]); 
        };

        Arrays.sort(indices, leaderboardOrder);

        String[] reordered = new String[players.length];
        for (int k = 0; k < indices.length; k++) {
            reordered[k] = players[indices[k]];
        }
        System.arraycopy(reordered, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"zed", "Alice", "bob", "charlie", "Aaron"};
        int[] scores = {100, 250, 250, 100, 250};
        int[] scoresSnapshot = Arrays.copyOf(scores, scores.length);

        rankPlayers(players, scores);

        System.out.println("Ranked players: " + Arrays.toString(players));
        System.out.println("Original scores (unchanged): " + Arrays.toString(scores));

        String[] expected = {"Aaron", "Alice", "bob", "charlie", "zed"};
        if (!Arrays.equals(players, expected)) {
            throw new AssertionError("Expected " + Arrays.toString(expected) + ", got " + Arrays.toString(players));
        }
        if (!Arrays.equals(scores, scoresSnapshot)) {
            throw new AssertionError("scores array was mutated!");
        }
        System.out.println("All leaderboard assertions passed.");
    }
}
