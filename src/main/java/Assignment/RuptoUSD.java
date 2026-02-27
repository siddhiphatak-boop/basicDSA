package Assignment;

import java.util.Scanner;

public class RuptoUSD
{
    //Input currency in rupees and output in USD.

    public static void main(String a[])
    {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the rupee to convert into USD:");
        int rupee = in.nextInt();

        int USD = 83;

        USD = rupee / USD;

        System.out.println("the USD is "+USD);
    }
}
