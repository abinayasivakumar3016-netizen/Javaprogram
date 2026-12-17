import java.util.Scanner;

public class SockMerchant {

    public static int sockMerchant(int n, int[] ar) {

        int[] count = new int[101];
        int pairs = 0;

        for (int i = 0; i < n; i++) {
            count[ar[i]]++;

            if (count[ar[i]] % 2 == 0) {
                pairs++;
            }
        }

        return pairs;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        System.out.println(sockMerchant(n, ar));

        sc.close();
    }
}