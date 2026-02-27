package Assignment2;

import java.util.Scanner;

public class Commissionper
{
    //Calculate Commission Percentage
    //formula :Commission Percentage=(Commission Amount / Total Sales)×100
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the total sales:");
        int sale = input.nextInt();
        System.out.print("Enter the commission :");
        double com = input.nextDouble();

        double CP = (com / sale)*100;
        System.out.println("the commission percentage is :"+CP+"%");

    }
}
