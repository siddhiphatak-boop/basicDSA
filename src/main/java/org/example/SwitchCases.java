package org.example;

import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

public class SwitchCases
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter a fruit:");
        String fruit = input.nextLine();

        System.out.println("enter a number:");
        int day = input.nextInt();

//        switch(fruit)
//        {
//            case "apple":
//                System.out.println("it red in color");
//                break;
//            case"orange":
//                System.out.println("it orange in color");
//                break;
//            case "banana":
//                System.out.println("it yellow in color");
//                break;
//            default:
//                System.out.println("invaild input");
//        }
        switch(day){

            case 1,2,3,4,5-> System.out.println("weekdays");
            case 6,7 -> System.out.println("weekend");

        }





    }
}

