package Assignment2;

import java.util.Scanner;

public class AverageN
{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter a numbers (to exit press 0):");
        int n = in.nextInt();

        int sum = 0;
        int count = 0;

        while(n!=0)
        {
            count++;
            sum= sum+n;
            n = in.nextInt();
            if(n==0)
            {
                break;
            }
        }
        int avg = sum/count;
        System.out.println("the average of the numbers is :"+avg);
    }
}
