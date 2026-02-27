package Assignment2;

import java.util.Scanner;

public class NcrNpr
{
    //Find Ncr & Npr
    //nCr (Combination)  nCr = n!/r!(n−r)!
    // nPr (Permutation)  nPr = n!/(n−r)!


    static int fact(int n) {
        int f = 1;

            for(int i = 1;i<=n;i++){
                f = f*i;
            }
            return f;
    }

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = input.nextInt();
        System.out.println("Enter r:");
        int r = input.nextInt();

        int NCR = fact(n)/(fact(r)*fact(n-r));

        int NPR = fact(n) / (fact(n-r));
        System.out.println("nCr (Combination) is :"+NCR);
        System.out.println("nPr (Permutation) is :"+NPR);

    }
}
