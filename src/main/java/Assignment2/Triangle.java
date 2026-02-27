package Assignment2;

import java.util.Scanner;

public class Triangle
{
    public static void main(String[] args)
    {


        Scanner input = new Scanner(System.in);
        System.out.println("Enter the base of the triangle:");
        int base = input.nextInt();


        int area = 0;
        int area1 = 0;

        Scanner option = new Scanner(System.in);
        System.out.println("Enter the area that you have to find\n traingle->1\nisosceles triangle ->2");
        int a = option.nextInt();


        switch (a)
        {

            case 1:
                System.out.println("Enter the height of the triangle:");
                int height = input.nextInt();
                area = (int)(0.5*base*height);
                System.out.println("Area of the triangle is :"+area);
                break;
            case 2:
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter equal side: ");
                double side = sc.nextDouble();

                double height1 = Math.sqrt((side*side)-(base*base)/4);
                area1 =(int)((base*height1)/2);
                System.out.println("Area of the isosceles of triangle is "+area1);

                break;
            default:
                System.out.println("invaild input");


        }






    }
}
