package Assignment2;

import java.util.Scanner;

public class SumOfADigitsOfNumber
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = input.nextInt();

        int temp = num;
        int sum =0;

        while(num!=0) {
            int rem = num % 10;
            num = num / 10;

            sum = sum + rem;
        }
        System.out.println("the sum is "+sum);
    }
}
