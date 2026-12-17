import java.util.Scanner;

public class PythagoreanTriplets {

    public static void generateTriplets(int limit) {

        for (int m = 2; m * m < limit; m++) {

            for (int n = 1; n < m; n++) {

                int a = m * m - n * n;
                int b = 2 * m * n;
                int c = m * m + n * n;

                if (c <= limit) {
                    System.out.println(a + " " + b + " " + c);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        int limit = sc.nextInt();

        generateTriplets(limit);

        sc.close();
    }
}