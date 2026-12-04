import java.util.Scanner;

class Example {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        String a = sc.next();
        System.out.println("Enter second number:");
        String b = sc.next();

        int x = Integer.parseInt(a, 16);
        int y = Integer.parseInt(b, 16);

        int result = x - y;

        System.out.println(result);
    }
}