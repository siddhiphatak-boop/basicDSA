package Assignment;

import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner (System.in);
        System.out.println("enter string to check palindrome");
        String arr= input.nextLine();
         //by indexing 4
       int len = arr.length();  //length print means 5

       String rev ="";
       int i = 0;

       for (i=len-1;i>=0;i--)
       {
           rev = rev+arr.charAt(i);   //concatination
       }
       if(arr.equals(rev))
       {
           System.out.println("palindrome");
       }
       else{
           System.out.println("not palindrome");
       }








    }


}
