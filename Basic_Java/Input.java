// package Basic_Java
// Cách để nhập dữ liệu từ bàn phím ( input )
import java.util.Scanner; // thư viện Scanner

public class Input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Your name is : ");
        String name = scanner.nextLine();
        System.out.println("Your age is :");
        int age = scanner.nextInt();
        System.out.println("Your name is :" + name + ", your age is :" + age);

        scanner.close();
    }
}
