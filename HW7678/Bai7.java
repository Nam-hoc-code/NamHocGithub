package HW7678;
import java.util.Scanner;
public class Bai7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào bảng cữu chương bạn muốn xem :");
        int number = scanner.nextInt();
        System.out.println("Bảng cữu chương " + number + " :" );
        for (int i = 1; i < 11; i++) {
            System.out.println(number + " * " + i + " = " + number*i);
        }
        scanner.close();
    }
}
