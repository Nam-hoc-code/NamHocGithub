package HW7678;
import java.util.Scanner;
public class Bai10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input fisrt number : ");
        double number1 = scanner.nextDouble();
        System.out.print("Input second number : ");         
        double number2 = scanner.nextDouble();
        System.out.print("Input third number : ");
        double number3 = scanner.nextDouble();
        System.out.print("Average for three numbers = " + (number1 + number2 + number3)/3);
        scanner.close();
    }
}
