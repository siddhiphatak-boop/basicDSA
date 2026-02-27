package Assignment;

import java.util.Scanner;

public class Simpleinterest
{
    //Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("enter principal:");
        int principal = in.nextInt();
        System.out.println("enter the time :");
        int time = in.nextInt();
        System.out.println("enter the annual rate of interest:");
        int rate = in.nextInt();


        //si = p*t*r/100

        int SI = (principal*time*rate)/100;
        System.out.println("Your interest is "+SI);

    }
}
