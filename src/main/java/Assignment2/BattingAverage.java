package Assignment2;

import java.util.Scanner;

public class BattingAverage
{
//Calculate Batting Average
    //Batting Average= Total Runs Scored /Number of Times Out

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter total runs scored: ");
        int runs = input.nextInt();

        System.out.print("Enter number of times out: ");
        int outs = input.nextInt();

        if(outs>0)
        {
            double avg = (double)runs/outs;
            System.out.println("the average batting is :"+avg);

        }
        else {
            System.out.println("the average batting cannot be calculated twhen outs are 0");
        }

    }
}
