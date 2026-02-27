package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Largest
{
    public static void main(String[] args)
    {
        Scanner a = new Scanner(System.in);


        System.out.println("Enter 1st number");
        int input1 = a.nextInt();
        System.out.println("Enter 2st number");
        int input2 = a.nextInt();
        System.out.println("Enter 2st number");
        int input3 = a.nextInt();

        //1st method

//        int max=input1;
//        if(input2>max)
//        {
//            max=input2;
//
//        } else if (input3>max)
//        {
//            max=input3;
//
//        }

        //2nd method


//        int max=0;
//        if(input1>input2)
//        {
//           max=input1;
//        }
//        else
//        {
//            max=input2;
//        }
//        if (input3>max)
//        {
//            max=input3;
//        }
//        System.out.println(max);


        //3rd method

        int max =Math.max(input3,Math.max(input1,input2));
        System.out.println(max);


    }
}
