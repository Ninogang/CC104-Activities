import java.util.*;
import java.text.*;

class MathOper2
{
    static Scanner input = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("0.00");

    public static void main(String args[])
    {


        System.out.print("Enter First Number :");
        int N1 = input.nextInt();
        System.out.print("Enter Second Number :");
        int N2 = input.nextInt();

        int Sum, Diff, Prod, Rem;

        double Quot;

        System.out.println("-------------------------------------");


        System.out.println("Sum = " + Sum(N1,N2));

        System.out.println("Difference = " + Diff(N1,N2));

        System.out.println("Product = " + Prod(N1,N2));

        System.out.println("Quotient = " + df.format(Quot(N1,N2)));

        System.out.println("Remainder = " + Rem(N1,N2));
    }


    public static int Sum(int x, int y)
    {
        int ans;
        ans = x + y;
        return ans;
    }
    public static int Diff(int x, int y)
    {
        int ans;
        ans = x - y;
        return ans;
    }
    public static int Prod(int x, int y)
    {
        int ans;
        ans = x * y;
        return ans;
    }
    public static double Quot(double x, double y)
    {
        double ans;
        ans = x / y;
        return ans;
    }
    public static int Rem(int x, int y)
    {
        int ans;
        ans = x % y;
        return ans;
    }
}


