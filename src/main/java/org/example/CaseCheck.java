package org.example;

import java.util.Scanner;

public class CaseCheck
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("enter a charater to check the case of it: ");
        char ch = in.next().trim().charAt(0);

        if(ch>='a'&&ch<='z')
        {
            System.out.println("lower case");
        }
        else {
            System.out.println("upper case");
        }
    }
}
