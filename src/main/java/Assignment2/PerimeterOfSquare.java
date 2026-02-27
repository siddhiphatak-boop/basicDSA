package Assignment2;

import java.sql.SQLOutput;
import java.util.Scanner;

public class PerimeterOfSquare
{
    //Perimeter Of Square

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the side of square");
        int side = input.nextInt();

        int Perimeter = 0;
        Perimeter = 4*side;
        System.out.println("the Perimeter Of Square is "+Perimeter);

    }
}
