package Assignment2;

import java.util.Scanner;

public class Electricitybill
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the unit :");
        int unit = input.nextInt();
        double billamount =0.0;

        if(unit<=100)
        {
            billamount = unit*1.5;
        }
        else if(unit<=200)
        {
            billamount = (100 * 1.5) + (unit - 100) * 2.5;
        }
        else
        {

            billamount = (100 * 1.5) + (100 * 2.5) + (unit - 200) * 4.0;
        }
        System.out.println("the total bill amount is :"+billamount);
    }
}
