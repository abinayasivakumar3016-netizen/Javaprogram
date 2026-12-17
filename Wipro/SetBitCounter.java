import java.util.Scanner;

public class SetBitCounter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {

            int num = i;
            int setBits = 0;

            while (num > 0) {

                if ((num & 1) == 1) {
                    setBits++;
                }

                num = num >> 1;
            }

            if (setBits == k) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}