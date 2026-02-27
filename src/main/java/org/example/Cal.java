package org.example;

import java.util.Scanner;

public class Cal
{
    public static void main(String[] args)
    {
        //take input from user until the use press x or X

        Scanner input = new Scanner(System.in);
        int result = 0;

        while(true)
        {
            //take operator as input
            System.out.println("enter the opration you have to perform:");
            char op = input.next().trim().charAt(0);
            if(op == '+' || op =='-'|| op=='*' || op=='%') {
                System.out.println("enter the first number:");
                int num1 = input.nextInt();
                System.out.println("enter the second number:");
                int num2 = input.nextInt();

                if (op == '+') {
                    result = num1 + num2;
                }
                if (op == '-') {
                    result = num1 - num2;
                }
                if (op == '*') {
                    result = num1 * num2;
                }

                if (op == '%') {
                    result = num1 % num2;
                }
                System.out.println("the answer of the opration is :" + result);
            }
            else if (op=='x' || op=='X')
                {
                    System.out.println("calculator ends");
                    break;
                }
                else
                {
                    System.out.println("invaild input");
                }








        }

    }
}
