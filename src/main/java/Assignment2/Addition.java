package Assignment2;

import java.util.Scanner;

public class Addition
{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("enter 1st number");
        int a = in.nextInt();
        System.out.println("enter 2nd number :");
        int b = in.nextInt();

        int ans =a+b;
        System.out.println("the Addition of the number is :"+ans);

    }
}
