package Assignment2;

import java.util.Scanner;

public class EquilateralTriangle
{
    //Area Of Equilateral Triangle

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the equal side of the triangle:");
        double a = input.nextDouble();

        Scanner option = new Scanner(System.in);
        System.out.println("Enter the area that you have to find\n Perimeter traingle->1\nEquilater triangle ->2");
        int options = option.nextInt();
        switch (options)
        {
            case 1:
                double Perimeter = 3*a;
                System.out.println("the Perimeter Of Equilateral Triangle is:"+Perimeter);
                break;
            case 2:
                double area = (Math.sqrt(3)/4*a*a);
                double area1 = Math.round(area);
                System.out.println("Area Of Equilateral Triangle is round figure :"+area1);
                System.out.println("Area Of Equilateral Triangle is :"+area);
                break;
            default:
                System.out.println("Invalid  input");
                break;


        }
    }
}
