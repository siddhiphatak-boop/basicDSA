package Assignment2;

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class Rhombus
{
    public static void main(String[] args)
    {
        Scanner option = new Scanner(System.in);
        System.out.println("Enter the area that you have to find\n Perimeter Rhombus->1\n Rhombus ->2");
        int options = option.nextInt();

        int Perimeter = 0;

        switch(options)
        {
            case 1:
                Scanner in = new Scanner(System.in);
                System.out.println("enter the length of a side of a rhombus :");
                int side = in.nextInt();

                Perimeter = 4*side;
                System.out.println(" the Perimeter of the rhombus is :"+Perimeter);
                break;
            case 2:

                Scanner input = new Scanner(System.in);
                System.out.println("Enter the length of the first diagonal:");
                int d1 = input.nextInt();
                System.out.println("Enter the length of the Second diagonal:");
                int d2 = input.nextInt();

                int area =(int)(0.5*d1*d2);
                System.out.println("Area of Rhombus is :"+area);
                break;
            default:
                System.out.println("Invaild input1");


        }


    }
}
