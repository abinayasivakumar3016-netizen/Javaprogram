/*Write a program to print the series x,x^2,x^3,x^4....x^n */
import java.util.Scanner;

class series
{
    int x, n;

    
    series()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();
    }

    void display()
    {
        int p = 1;

        for(int i = 1; i <= n; i++)
        {
            p = p * x;
            System.out.print(p);
            if(i<n)
            {
                System.out.print(" , ");
            }
        }
    }

    public static void main(String args[])
    {
        series obj = new series();
        obj.display();
    }
}
