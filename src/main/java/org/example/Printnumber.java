package org.example;

import java.util.Scanner;

public class Printnumber
{
    public static void main(String[] args)
    {
        //Q:print 1 to 5

//        for ( int count=1;count<=5;count++)
//        {
//            System.out.println(count);
//        }
        //print 2's table
//        for(int count =1;count<=10;count +=1)
//        {
//            System.out.println(2*count);
//        }
        //print 1 to n
        Scanner input = new Scanner(System.in);
        System.out.println("enter a number which table you want to print");
        int number = input.nextInt();
//        for(int i=1;i<=10;i+=1)
//        {
//            System.out.println(i*number);
//        }



        /*
              Syntax
              initialise
              while(condition)
              {
                //body
                increament
              }

         */
//        int i=1;
//        while(i<=10)
//        {
//            System.out.println(i*number);
//            i+=1;
//        }
        //do -while loop
        /*
        initiailse
        do{
        //body
        }while(condition)
         */
        int i=1;
        do{
            System.out.println(i*number);
            i+=1;
        }while(i<=10);

    }



}
