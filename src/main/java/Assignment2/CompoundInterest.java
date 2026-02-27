package Assignment2;

import java.util.Scanner;

public class CompoundInterest
{
    //Compound Interest (CI)=P(1+(R/100)^T−P
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Principal amount :");
        double p = input.nextInt();

        System.out.println("Enter the rate of interest :");
        double r = input.nextInt();
        System.out.println("Enter the time :");
        double t = input.nextInt();

        double amount = p * Math.pow(1+r/100,t);
        double CI = amount - p;
        System.out.println("the amount is :"+amount);
        System.out.println("the CI is :"+CI);
    }
}
