package org.example;

import java.util.Scanner;

public class Reverse
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner (System.in);
        System.out.println("enter the number to check it is palindrome or not:");
        int arr = input .nextInt();

        int number = arr; //12345
         int ans = 0;//6  //65


        while(arr>0)

        {
            int rem = arr%10;  //6  //5
            arr = arr/10;   //12345   //1234

            ans = ans * 10 + rem;   //1: 0=0*10+6==6    //2:6=6*10+5==65
        }


        if(number==ans)
        {
            System.out.println("the number is palindrome"+ans);

        }
        else {
            System.out.println("is not palindrome");



        }


    }

}
