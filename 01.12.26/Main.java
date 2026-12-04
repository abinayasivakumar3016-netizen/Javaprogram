import java.util.Scanner;

class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a, b, sum = 0, carry = 0;
        int base = 1, digit;

        System.out.print("Enter first binary number: ");
        a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        b = sc.nextInt();

        
        while (a > 0 || b > 0 || carry > 0)
        {
            digit = a % 10 + b % 10 + carry;

            sum = sum + (digit % 2) * base;
            carry = digit / 2;

            a = a / 10;
            b = b / 10;
            base = base * 10;
        }

        
        int octal = 0;
        base = 1;

        while (sum > 0)
        {
            int group = sum % 1000;
            int value = 0, power = 1;

            for (int i = 0; i < 3 && sum > 0; i++)
            {
                value = value + (sum % 10) * power;
                power = power * 2;
                sum = sum / 10;
            }

            octal = octal + value * base;
            base = base * 10;
        }

        System.out.println("Octal result = " + octal);
    }
}