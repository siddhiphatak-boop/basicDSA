package Assignment2;

import java.util.Scanner;

public class VolumeOfSphere
{
    //Volume Of Sphere

    public static void main(String[] args)
    {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius of the Sphere:");
        int r = input.nextInt();

        double Volume = (4.0/3)*Math.PI*Math.pow(r,3);
        System.out.println("Volume Of Sphere is :"+Volume);
    }

}
