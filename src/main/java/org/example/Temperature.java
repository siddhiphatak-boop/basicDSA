package org.example;

import java.util.Scanner;

public class Temperature
{
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the todays temp in C");
        float temp = input.nextFloat();
        float tempf = temp *9/5+32;
        System.out.println("temp in faranate is "+tempf);
    }
}
