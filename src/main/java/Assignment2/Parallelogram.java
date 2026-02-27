package Assignment2;

import java.util.Scanner;

public class Parallelogram
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the base :");
        int base = input.nextInt();
        System.out.println("enter the height of parallelogram :");
        int height = input.nextInt();

        int area = 0 ;
        area = base*height;

        System.out.println("Are of the parallelogram is :"+area);
    }
}
