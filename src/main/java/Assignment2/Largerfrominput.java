package Assignment2;

import java.util.Scanner;

public class Largerfrominput {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the number (to exite press 0):");
        int n = input.nextInt(); //1

        int a= 0;

        while(n!=0)
        {
            if(n>a)
            {
                a=n;
            }
            n = input.nextInt();
        }
        System.out.println("the largest number is :"+a);

    }
}
