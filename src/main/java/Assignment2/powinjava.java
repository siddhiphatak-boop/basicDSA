package Assignment2;

import java.util.Scanner;

public class powinjava
{

    //Power In Java
    //power = a^b
    //a==base
    //b= exponent

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the base number :");
        int base = in.nextInt();
        System.out.println("Enter the exponent number :");
        int exponent = in.nextInt();

        double power = Math.pow(base,exponent);
        System.out.println("the power is :"+power);

    }
}
