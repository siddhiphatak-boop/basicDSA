package Assignment;

import java.util.Scanner;

public class Fibo
{

    //To calculate Fibonacci Series up to n numbers.
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the nth number:");
        int n = input .nextInt();

        int p = 0;
        int i = 1;

        int count = 2;

        while(count <= n)
        {
            int temp = i;
            i= i+p;
            p = temp;
            count++;
        }
        System.out.println(i);


    }
}
