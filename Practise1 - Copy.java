// Taking input from user

import java.util.Scanner;
class Practise2
{
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args)
    {
        System.out.print("Enter first number :");
        int a = sc.nextInt();

        System.out.print("Enter Second Number :");
        int b = sc.nextInt();

        System.out.println("The addition is =" + (a + b));

        sc.close();
    }
}