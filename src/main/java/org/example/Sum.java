package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Sum {
    public static void main()
    {
        Scanner input =new Scanner(System.in);
        System.out.println("enter 1st no:");
        int a = input.nextInt();
        System.out.println("enter 2nd no:");
        int b = input.nextInt();

        int sum = a+b;
        System.out.println("the sum of two interger is "+sum);

    }
}
