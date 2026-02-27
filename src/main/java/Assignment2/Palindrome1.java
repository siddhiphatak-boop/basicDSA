package Assignment2;

import java.util.Scanner;

public class Palindrome1
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the number :");
        int n = input.nextInt();  //121
        int org = n;
        int temp = n;  //121
        int rev = 0;

        while(n!=0)
        {
            temp = n%10;   //1
            n = n / 10;   //12
            rev = rev * 10 +temp;
        }
        if(org == rev)
        {
            System.out.println("the number is  Palindrome :");
        }
        else {
            System.out.println("the number is not palindrome:");

        }
    }
}
