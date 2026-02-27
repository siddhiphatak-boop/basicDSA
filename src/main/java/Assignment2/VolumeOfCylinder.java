package Assignment2;

import java.util.Scanner;

public class VolumeOfCylinder
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius of the circlar base of the cyclinder:");
        int r = input.nextInt();
        System.out.println("Enter the height of the cylinder:");
        int h = input.nextInt();

        double volume = Math.PI*r*r*h;
        System.out.println("The Volume Of Cylinder is :"+volume);
    }
}
