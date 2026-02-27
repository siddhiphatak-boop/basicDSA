package Assignment2;

import java.util.Scanner;

public class productandsum
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = input.nextInt();   //234
        int sum = 0;
        int product = 1;

        while(n>0)
        {
            int digit = n%10;  //4
            sum = sum+digit; //0+4=4

            product = product*digit;  //0+4
            n = n/10;                //23


        }
        int ans = product - sum;
        System.out.println("the sum and product is "+ans);


    }
}
