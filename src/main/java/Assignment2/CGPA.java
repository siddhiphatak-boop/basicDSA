package Assignment2;

import java.util.Scanner;

public class CGPA
{
    //Calculate CGPA Java Program
    //CGPA=(totalGradePoint×Credits)/(totalCredits)
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of subject:");
        int sub = input.nextInt();

        double totalGP = 0;
        int totalC = 0;

        for(int i = 1;i<=sub;i++)
        {
            System.out.println("Enter the grade of "+i+":");
            double grade = input.nextDouble();

            System.out.println("Enter the credits of "+i+":");
            int credit = input.nextInt();

            totalGP = totalGP +grade*credit;
            totalC = totalC+credit;
        }
        double CGPA = totalGP/totalC;
        System.out.println("the CGPA is :"+CGPA);
    }
}
