package Assignment2;

import java.util.Scanner;

public class Sumofinput
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number (enter 0 to exit):");

        int sum = 0;
        int n = input.nextInt();

        while (n!=0)
        {
            sum = sum+n;
            n = input.nextInt();
            if (n==0)
            {
                break;
            }
        }

        System.out.println("the sum of the entered number is :"+sum);

    }
}
