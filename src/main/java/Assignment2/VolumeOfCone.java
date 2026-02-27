package Assignment2;

import java.util.Scanner;

public class VolumeOfCone
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the radius of a cone:");
        double r = input.nextDouble();

        System.out.println("ENter the height of a cone :");
        double h = input .nextDouble();

        double volume = (1.0 / 3) * Math.PI * r * r * h;
        System.out.println("the Volume Of Cone is :"+volume);
    }
}
