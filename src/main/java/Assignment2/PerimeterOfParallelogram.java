package Assignment2;

import java.util.Scanner;

public class PerimeterOfParallelogram
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the leght of side a :");
        int a = input.nextInt();
        System.out.println("Enter the lenght of b:");
        int b = input.nextInt();

        int Perimeter = 2*(a+b);
        System.out.println("Perimeter Of Parallelogram is "+Perimeter);
    }
}
