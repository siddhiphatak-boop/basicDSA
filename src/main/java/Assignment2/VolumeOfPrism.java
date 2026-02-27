package Assignment2;

import java.util.Scanner;

public class VolumeOfPrism
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("enter the length os prism");
        int l =input.nextInt();
        System.out.println("enter the widht os prism");
        int w = input.nextInt();
        System.out.println("enter the height os prism");
        int h = input.nextInt();

        int basearea =0;
        basearea = l*w;

        int Volume = basearea*h;
        System.out.println("Volume Of Prism is :"+Volume);
    }
}
