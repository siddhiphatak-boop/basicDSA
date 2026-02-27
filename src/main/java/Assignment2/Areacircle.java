package Assignment2;

import java.util.Scanner;

public class Areacircle
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the radius of circle:");
        float radius = in.nextFloat();

        float area = (float) Math.PI*radius*radius;

        System.out.println("area of circle is :"+area);





    }
}
