package Assignment;

import java.util.Scanner;

public class Greetingmsg
{
    public static void main(String[] args)
    {
        Scanner input  = new Scanner(System.in);
        System.out.println("enter your name :");
        String name = input.nextLine();
        System.out.println("i love you "+name);


    }
}
