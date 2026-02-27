package Assignment2;

import java.util.Scanner;

public class FutureInvestmentValue
{
    //FutureInvestmentValue = P(1+(R/100)^T
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the principal value:");
        double P = input.nextInt();
        System.out.println("Enter the Rate of interest::");
        double R = input.nextInt();
        System.out.println("Enter the time period:");
        int T = input.nextInt();


        double FIV = P* Math.pow( (1 + R / 100) , T);

        System.out.println("The Future investment value is :"+FIV);


    }
}
