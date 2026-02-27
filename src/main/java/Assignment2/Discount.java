package Assignment2;

import java.util.Scanner;

public class Discount
{
    //Discount Amount = (Discount % × Marked Price) / 100
    //
    //Final Price = Marked Price − Discount Amount

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the marked price of the product:");
        int mp = input.nextInt();
        System.out.println("Enter the discount percentage of the product;");
        int dp = input.nextInt();

        double DA = (mp*dp)/100;
        double FP = (mp-DA);
        System.out.println("the discount amount of the product is :"+DA);
        System.out.println("the final price of the product is :"+FP);
    }
}
