/*Write a java program to print the series:1 + 1/x+1/x^2+.....+1/x^n */
import java.util.Scanner;
class SeriesDiv
{
    int x, n;

    SeriesDiv(int a, int b)
    {
        x = a;
        n = b;
    }

    void display()
    {
        int p = 1;

        for(int i = 0; i < n; i++)
        {
            System.out.print("1/" + p);
            if(i<n-1)
            {
                System.out.print(" + ");
            }
            p = p * x;
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        SeriesDiv obj = new SeriesDiv(x, n);
        obj.display();
    }
}