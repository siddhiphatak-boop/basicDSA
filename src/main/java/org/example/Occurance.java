package org.example;

import java.util.Scanner;

public class Occurance
{
    public static void main(String[] args)
    {
        Scanner  input = new Scanner(System.in);
        int arr = 123345;
        System.out.println("enter the number which count you want :");
        int n = input.nextInt();
        int count = 0;

        while(arr>0)
        {
            int rem = arr % 10;
            if(rem==n){
                count++;
            }
            arr = arr/10;

        }
        System.out.println("the count of 3 is :"+count);




    }
}
