package Assignment2;

import java.util.Scanner;

public class Reversstring
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the String :");
        String s = input.nextLine();
        String rev = "";
        for(int i = s.length()-1; i>=0; i--)
        {
            rev = rev + s.charAt(i);
        }
        System.out.println("the revers string is :"+rev);
    }
}
