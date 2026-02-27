package org.example;

public class Condition
{
    public static void main() {
//        //if condition
//        int a = 10;
//        if(a==10)
//        {
//            System.out.println(a);
//
//        }
        //while loop
//        int count = 1;
//        while(count<=5){
//            System.out.println(count);
//            count++;

        //for loop
//        for(int count=1;count<=5;count++)
//
//    {
//        System.out.println(count);
//
//    }
        //if condition
        int salary=1000;
//        if (salary>1000)
//        {
//            salary=salary+2000;
//        }
//        else {
//            salary=salary+1000;
//        }
//        System.out.println("salary is "+salary);
        //multiple if-else
        if(salary>1000)
        {
            salary+=2000;
        }
        else if(salary>2000)
        {
            salary+=3000;
        }
        else
        {
            salary+=4000;
        }
        System.out.println("salary is"+salary);

    }
}
