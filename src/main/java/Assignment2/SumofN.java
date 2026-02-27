package Assignment2;

import java.util.Scanner;

public class SumofN
{
    //Sum Of N Numbers

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = input.nextInt();//4

        int sum = 0;

        for(int i = 1;i<=n;i++) //i =2
        {
            sum =  sum + i; //1
        }
        System.out.println("the sum is "+sum);



    }
}
