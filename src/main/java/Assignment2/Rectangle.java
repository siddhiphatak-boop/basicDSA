package Assignment2;

import java.util.Scanner;

public class Rectangle
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("enter the length of the rectangle:");
        int length = input.nextInt();

        System.out.println("enter the breadth of the rectangle:");
        int breadth = input.nextInt();

        int Perimeter =0;
        int Area =0;



        Scanner option = new Scanner(System.in);
        System.out.println("Enter the area that you have to find\n Perimeter Rectangle->1\n Rectangle->2");
        int options = option.nextInt();

        switch (options)
        {
            case 1:
                Perimeter=2*(length+breadth);
                System.out.println("the perimeter is "+ Perimeter);
                break;

            case 2:
                Area = length*breadth;
                System.out.println("area of the reactangle is :"+Area);

            default:
                System.out.println("Invaild input");

        }


    }
}
