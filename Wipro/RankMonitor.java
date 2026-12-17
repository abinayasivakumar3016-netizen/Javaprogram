import java.util.Scanner;

public class RankMonitor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int minRank = Integer.MAX_VALUE;
        int count = 0;

        for (int i = 0; i < n; i++) {

            int rank = sc.nextInt();

            if (rank < minRank) {

                minRank = rank;
                count++;

            }
        }

        // First rank is not counted
        System.out.println(count - 1);

        sc.close();
    }
}