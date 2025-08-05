package HW7678;
import java.util.Scanner;
public class Bai6 {
    public double multiplication(double number1,double number2) {
        return number1 * number2;
    }
    public double addition(double number1,double number2) {
        return number1 + number2;
    }
    public double subtraction(double number1,double number2) {
        return number1 - number2;
    }
    public double division(double number1,double number2) {
        return number1 / number2;
    }
    public double remainder(double number1,double number2) {
        return number1 % number2;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input fisrt number :");
        double number1 = scanner.nextDouble();
        System.out.print("Input second number :");
        double number2 = scanner.nextDouble();
        Bai6 math = new Bai6();
        System.out.println(number1 + " + " + number2 + " = " + math.addition(number1, number2));
        System.out.println(number1 + " - " + number2 + " = " + math.subtraction(number1, number2));
        System.out.println(number1 + " * " + number2 + " = " + math.multiplication(number1, number2));
        System.out.println(number1 + " / " + number2 + " = " + math.division(number1, number2));
        System.out.println(number1 + " % " + number2 + " = " + math.remainder(number1, number2));
        scanner.close();


    }
}
