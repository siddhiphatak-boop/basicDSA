package Assignment2;

import java.util.Scanner;

public class SumEvenoddneg
{
    //Write a program to print the sum of negative numbers,
    // sum of positive even numbers and the
    // sum of positive odd numbers from a list of numbers (N) entered by the user.
    // The list terminates when the user enters a zero.

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the numbers(press 0 to exit):");

        int sumneg = 0;
        int sumpeven = 0;
        int sumpodd=0;

        while (true)
        {
            int num = input.nextInt();
            if(num==0)
            {
                break;
            }
            if(num<0)
            {
                sumneg +=num;
            }
            else if (num>=1 && num %2==0)
            {
                sumpeven +=num;
            }
            else {
                sumpodd +=num;
            }
        }
        System.out.println("the sum of negative number is "+sumneg);
        System.out.println("The sum of postive even number is "+sumpeven);
        System.out.println("The sum of positive odd number is "+sumpodd);

    }
}
