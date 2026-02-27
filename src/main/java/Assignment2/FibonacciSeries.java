package Assignment2;

import java.util.Scanner;

public class FibonacciSeries
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();


        int a = 0;
        int b = 1;

        int count =2;
        System.out.println("Fibonacci Series: " + a + " " + b);


        int temp =0;
        while (count<=n)
        {
//            temp = a+b;  //temp = b
//            a=b;         //b= a+b;
//            b= temp;     //a=temp
            temp = b;
            b= a+b;
            a=temp;
            System.out.println(""+b);
            count ++;

        }
    }
}
