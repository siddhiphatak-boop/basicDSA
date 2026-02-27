package Assignment2;

import java.util.Scanner;

public class Armstrong
{
    //Armstrong Number In Java

    public static void main(String[] args) {

        Scanner input =  new Scanner(System.in);
        System.out.println("Enter the number to check armstrong number or not:");
        int num = input.nextInt();   //153

        int n = num;  //153   //15
        int temp = num;  //153
        int count =0;

        double sum = 0;
        //count the digit
        while(num>0) //true
        {
            num = num/10;  //15  //1
            count++;         //1
        }
        while(temp>0)   //true
        {
            int rem = temp%10;   //3
            sum = sum + Math.pow(rem,count);    //(3,1)
            temp = temp /10;
        }
        if(sum==n)
        {
            System.out.println("Aemstrong number");
        }
        else
        {
            System.out.println("not a Armstrong number");
        }

    }
}
