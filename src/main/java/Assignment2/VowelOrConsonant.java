package Assignment2;

import java.util.Scanner;

public class VowelOrConsonant
{
    //a,e,i,o,u
    public static void main(String[] args) {


        while(true)
        {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter the to check the vowel:");
            char ch = input.next().charAt(0);

            if(ch =='a'|| ch == 'e' || ch == 'i' || ch == 'o'
                    || ch == 'u' || ch=='A' || ch == 'E' || ch =='I' || ch =='O' || ch =='U')
            {
                System.out.println("is a vowel");
            }
            else {
                System.out.println("Consonant");
            }

        }



    }
}
