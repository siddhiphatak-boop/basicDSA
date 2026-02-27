package Assignment2;

import java.util.Scanner;

public class factors
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = input.nextInt();
        System.out.println("the factorial is"+n+"are :");

        for (int i = 1; i<=n;i++)
        {
            if(n%10==0)
            {
                System.out.println(i);
            }
        }
    }
}
