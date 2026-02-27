package Assignment;

import java.util.Scanner;

public class Max
{
    //Take 2 numbers as input and print the largest number
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter 2 numbers:");
        int n1 = input .nextInt();
        int n2 = input.nextInt();

        int max=Math.max(n1,n2);
        System.out.println("the max is :"+max);

        int min = Math.min(n1,n2);
        System.out.println("the min is :"+min);


    }
}
