package Assignment2;

import java.util.Scanner;

public class PerimeterOfCircle
{
    //Perimeter Of Circle

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius of the the circle :");

        double radius = input.nextDouble();

        double Perimeter = 2*Math.PI*radius;

        System.out.println("Perimeter Of Circle is :"+Perimeter);


    }
}
