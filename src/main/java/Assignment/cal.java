package Assignment;

import java.util.Scanner;

public class cal
{
    public static void main(String[] args)
    {
        //Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
        Scanner in = new Scanner(System.in);


        int result = 0;
        while(true) {
            System.out.print("enter the operation you have to perform:");
            char op = in.next().trim().charAt(0);
            if (op == '+' || op == '-' || op == '*' || op == '/')
            {
                System.out.println("enter the 1st number:");
                int num1 = in.nextInt();
                System.out.println("enter the 2nd number:");
                int num2 = in.nextInt();

                if (op == '+') {
                    result = num1 + num2;
                }
                if (op == '-') {
                    result = num1 - num2;
                }
                if (op == '*') {
                    result = num1 * num2;
                }
                if (op == '/') {
                    result = num1 / num2;
                }
                System.out.println(" The result :" + result);
            } else if (op == 'z' || op == 'Z') {
                System.out.println("calculator end");
            }
            else {
                System.out.println("invalid input");
            }

        }
    }
}
