package Assignment2;

import java.util.Scanner;

public class VolumeOfPyramid
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter base side of pyramid :");
        int side = input.nextInt();

        System.out.println("Enter the height of the pyramid :");
        int height = input.nextInt();

        double basearea = Math.pow(side,2);  //side*side

        double volume = (1.0/3)*basearea*height;
        System.out.println("volume of the sphere is :"+volume);


    }
}
