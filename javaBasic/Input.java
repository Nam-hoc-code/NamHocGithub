package javaBasic;
// Cách để nhập dữ liệu từ bàn phím ( input )
import java.util.Scanner; // thư viện Scanner

public class Input {
    // public static void main(String[] args) {
    //     Scanner scanner = new Scanner(System.in);

    //     System.out.printf("Your name is : ");
    //     String name = scanner.nextLine();
    //     System.out.println("Your age is :");
    //     int age = scanner.nextInt();
    //     System.out.println("Your name is :" + name + ", your age is :" + age);
    //     scanner.close();
    // }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap tuoi :");
        int age = sc.nextInt();
        System.out.println("Nhap ten :");
        sc.nextLine(); // *** (Vấn đề chính nằm ở việc nextInt ko nhận dấu enter(new line))
        String name  = sc.nextLine();
        System.out.println("Name is :" + name + " and age is : " + age);
        sc.close();
    }

}



