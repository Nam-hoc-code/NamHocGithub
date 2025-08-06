package javaBasic;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
        System.out.println("Select features for the program :");
        System.out.println("++ -------------- ^");
        System.out.println("| 1 . Addition    |");
        System.out.println("| 2 . Subtraction |");
        System.out.println("| 3 . Exit        |");
        System.out.println("-----------------++");

        System.out.printf("Enter your features you want use (ex : 1 or 2 or 3) :");

        option = scanner.nextInt();


        switch (option) {
            case 1:
                System.out.println("You select addition");
                break;
            case 2:
                System.out.println("You select subtraction");
                break;
            case 3:
                System.out.println("Exited program");
                // System.exit(0); // Dừng chương trình 
                // break; // dùng một khối lệnh case, while.
            default:
                System.out.println("Invalid selection. Please try again.");
        }
    } while (option < 1 && option > 3);

    scanner.close();

    }
}
