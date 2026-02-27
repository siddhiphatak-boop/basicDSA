package Assignment;

import java.util.Scanner;

public class Armstrong
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number to check armstrong");
        int num = input.nextInt();

        int og = num;  //og=153

        int temp =num;
        double sumup = 0;


        int count = 0;  //3

        //logic to count a number

        while(num>0)      //to check the no of digites
        {
            num = num /10;
            count++;
        }

        // calculate the armstrong number
        while(temp>0)
        {
            int rem = temp%10;// reminder
           sumup = sumup + Math.pow(rem,count);
           temp = temp/10;
        }

        if(og==sumup)
        {
            System.out.println("the number armstrong");

        }
        else {
            System.out.println("the number is not armstrong");
        }

    }
}
