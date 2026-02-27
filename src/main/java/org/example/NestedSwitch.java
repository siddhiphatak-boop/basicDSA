package org.example;

import java.util.Scanner;

public class NestedSwitch
{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int empolyId = in.nextInt();

        String department = in.next();

        switch (empolyId) {
            case 1 -> System.out.println("emoplyee1 name ");
            case 2 -> System.out.println("empolyee 2 name ");
            case 3 -> {
                switch (department) {
                    case "it" -> System.out.println("it department");
                    case "suport" -> System.out.println("suport department");
                    case "management" -> System.out.println("mangement department");
                    default -> System.out.println("no department");
                }
            }
            default -> System.out.println("invaild input");
        }
    }
}
