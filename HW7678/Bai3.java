package HW7678;

import java.util.Scanner;

public class Bai3 {
    public double division (double number1, double  number2) {
        return number1 / number2;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        double number1 = scanner.nextDouble();
        System.out.print("Enter the second number : ");
        double number2 = scanner.nextDouble();
        Bai3 divide = new Bai3();
        if (number2 == 0 || number1 == 0) {
            System.out.println("result = 0 ");
        } else {
        System.out.println("Divide two numbers : " + divide.division(number1, number2)); 
        }
        scanner.close();
    }
}
