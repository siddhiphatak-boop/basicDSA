package Assignment2;

import java.util.Scanner;

public class LeapYearOrNot
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the year");
        int year = input.nextInt();

        if(year %400 ==0 || (year % 4 ==0 && year % 100 !=0))
        {
            System.out.println("this is a leap year");
        }
        else
        {
            System.out.println("this is not a leap year");
        }
    }
}
