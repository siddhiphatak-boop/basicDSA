package Assignment2;

import java.util.Scanner;

public class TSACube
{
    //Total Surface Area Of Cube

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the side of the cube ");
        int side = in.nextInt();

        double TSA = 6*Math.pow(side,2);
        System.out.println("the Total Surface Area Of Cube is :"+TSA);
    }
}
