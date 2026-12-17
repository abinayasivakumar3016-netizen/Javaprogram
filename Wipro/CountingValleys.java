import java.util.Scanner;

public class CountingValleys {

    public static int countingValleys(int n, String path) {

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (path.charAt(i) == 'U') {
                level++;
            } else {
                level--;
            }

            if (level == 0 && path.charAt(i) == 'U') {
                valleys++;
            }
        }

        return valleys;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String path = sc.next();

        System.out.println(countingValleys(n, path));

        sc.close();
    }
}