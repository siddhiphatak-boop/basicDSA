package Assignment2;

import java.util.Scanner;

public class CurvedSurfCyli
{
    //Curved Surface Area Of Cylinder
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the radius of the cylinder:");
        int r = in.nextInt();
        System.out.println("Enter the height  of the ccylinder:");
        int h = in.nextInt();

        double CSA = 0;
        CSA = 2*Math.PI*r*h;
        System.out.println("the Curved Surface Area Of Cylinder is : "+CSA);


    }
}
