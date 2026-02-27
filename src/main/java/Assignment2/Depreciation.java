package Assignment2;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Depreciation
{

    //Depreciation=(Cost Price−Scrap Value/Useful Life

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the cost price :");
        double CP = in.nextDouble();
        System.out.println("Enter the scrap value : ");
        double SV = in.nextDouble();
        System.out.println("Enter th use life or time :");
        int UL = in.nextInt();

        double dep = 0;
        dep = (CP-SV)/UL;
        System.out.println("the Depreciation value is :"+dep);
    }
}
