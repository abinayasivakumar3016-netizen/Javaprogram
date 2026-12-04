import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        int x = Integer.parseInt(a, 16);
        int y = Integer.parseInt(b, 16);

        int result = x - y;

        System.out.println(result);
    }
}