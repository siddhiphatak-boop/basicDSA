package Assignment2;

import java.util.Scanner;

public class HCF
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b= input.nextInt();

        while(b!=0)
        {
            int temp = b;
            b = a%b;
            System.out.println(b);
            a= temp;

        }
        System.out.println(a);
    }
}
