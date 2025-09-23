package Baitap;
import java.util.Scanner;
public class Bai5 {

    int multiplication (int number1, int number2){
        return number1 * number2;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int number1 = scanner.nextInt();
        System.out.println("Enter the second number : ");
        int number = scanner.nextInt();
        Bai5 multiplication = new Bai5();
        System.out.println("result = " + multiplication.multiplication(number1, number));
        scanner.close();
    }
}
