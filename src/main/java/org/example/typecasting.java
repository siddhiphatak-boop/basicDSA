package org.example;

import java.util.Scanner;

public class typecasting
{
     public static void main()
     {
         Scanner input = new Scanner(System.in);
        // int a = input.nextFloat();//this is not allowed typecasting error

         // we have an solution for this is
         int a= (int)(97.68f); //this is allowed
         int b = 'A';
         System.out.println("नमस्कार");


    }
}
