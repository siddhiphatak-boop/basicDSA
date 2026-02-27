package Assignment2;

import java.util.Scanner;

public class Evendayinmon
{

   // Kunal is allowed to go out with his friends only on the
   // even days of a given month. Write a program to count the number of
   // days he can go out in the month (of August). no input just int month = 31;
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the days in the month:");
        int month = input.nextInt();

        int day =0;
        int count =0;

        for(int i = 1; i<=month;i++)
        {
            if(i%2==0)
            {
                count ++;
            }
        }
        System.out.println("Kunal can go out on"+count+"days");
    }
}
