package Assignment2;

import java.util.Scanner;

public class AverageMarks 
{
    //Calculate Average Marks

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the marks of each subject:");
        int marks = input.nextInt();
        
        int sum = 0;
        int count = 0;
        while(count<=marks)
        {
            count++;
            sum = sum+marks;
            System.out.println("Enter the marks of "+count+":");
            marks = input.nextInt();
        }
        double average = sum/count;
        System.out.println("The average marks is :"+average);
        
    }
}
