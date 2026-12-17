import java.util.Scanner;

public class BinaryVirus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] v = new int[N];

        // Read array elements
        for (int i = 0; i < N; i++) {
            v[i] = sc.nextInt();
        }

        // Read number of spikes
        int n = sc.nextInt();

        // Remove last n binary digits
        for (int i = 0; i < N; i++) {
            v[i] = v[i] >> n;
        }

        // Print final array
        for (int i = 0; i < N; i++) {
            System.out.print(v[i] + " ");
        }

        sc.close();
    }
}