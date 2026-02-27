package Assignment2;

import java.util.Scanner;

public class PerfectNumber
{
    //Perfect Number In Java
    //6 la divied karayche  by 2 ne ani mg  tya pratek hyache sum karyche aani  same aale pahile
    //6 = 1,2,3= 1+2+3= 6
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number:");
        int num = input.nextInt();  //6

        int sum = 0;

        for(int i = 1; i<=num/2; i++)
        {
            if (num %i== 0)
            {
                sum  = sum + i;
            }
        }
        if(sum==num)
        {
            System.out.println("perfect number");
        }
        else
        {
            System.out.println("not perfect number");
        }
    }
}
