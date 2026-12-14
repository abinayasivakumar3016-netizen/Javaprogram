import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        Integer[] indexes = new Integer[players.length];

        // Store array indexes
        for (int i = 0; i < players.length; i++) {
            indexes[i] = i;
        }

        // Sort indexes using custom Comparator
        Arrays.sort(indexes, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {

                // Descending order of scores
                if (scores[a] != scores[b]) {
                    return Integer.compare(scores[b], scores[a]);
                }

                // Alphabetical order (case-insensitive)
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        // Create sorted player array
        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < players.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        // Copy sorted players back
        for (int i = 0; i < players.length; i++) {
            players[i] = sortedPlayers[i];
        }
    }

    public static void main(String[] args) {

        String[] players = {"Zara", "alex", "Bob", "ALex", "John"};
        int[] scores = {90, 95, 90, 95, 85};

        rankPlayers(players, scores);

        System.out.println("Leaderboard:");

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i]);
        }
    }
}