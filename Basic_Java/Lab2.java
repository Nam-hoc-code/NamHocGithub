// Bài 1: Cho phương trình ax + b = 0
// Viết chương trình nhập vào 2 số nguyên a và b. Tính toán nghiệm của phương trình
// trên

package Basic_Java;
// import java.util.Scanner;
// public class Lab2 {
//  public static void main(String[] args) {
//     Scanner scanner = new Scanner(System.in);
//     System.out.println("Nhập vào a,b của phương trình ax + b = 0: "); 
//     int a = scanner.nextInt();
//     int b = scanner.nextInt();
//     if (a == 0 && b == 0){
//         System.out.println("Phương trình vô số nghiệm.");
//     }
//     else if (a == 0 && a != 0){
//         System.out.println("Phương trình vô nghiệm.");
//     }
//     else {
//         float x;
//         x = - b / a;
//         System.out.println( "Nghiệm của phương trình là : " + x );
//     }
//     scanner.close();
//  }
// }


// Bài 2: Cho phương trình: ax^2 + bx + c = 0
// Viết chương trình nhập vào 3 số nguyên a, b, c. Tính toán nghiệm của phương trình
// trên

// import java.util.Scanner;

// public class Lab2 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         int a;
//         int b;
//         int c;
//         System.out.println("ax^2 + bx + c = 0");
//         System.out.println("Enter a,b,c :");
//         System.out.printf("a = ");
//         a = scanner.nextInt();
//         System.out.printf("b = ");
//         b = scanner.nextInt();
//         System.out.printf("c = ");
//         c = scanner.nextInt();
//         double delta;
//         delta = (Math.pow(b, 2) - 4 * a * c);
//         if (delta < 0 ){
//             System.out.println("Phuong trinh vo nghiem");
//         }
//         else if (delta == 0){
//             double x = - b / (2*a);
//             System.out.println("Nghiem kep : x = " + x);
//         }
//         else {
//             double x1 = (- b + Math.sqrt(delta)) / (2 * a);
//             double x2 = (- b - Math.sqrt(delta)) / (2 * a);
//             System.out.println("Phuong trinh 2 nghiem phan biet :");
//             System.out.printf("x1 = " + x1);
//             System.out.printf("   x2 = " + x2);
//         }
//         scanner.close();

        
//     }
// }



// Bài 3: Viết chương trình tính số tiền điện (in kết quả ra console)
// Yêu cầu: nhập vào số điện, sau đấy tính số tiền dựa vào quy luật sau:
// - Nếu số điện sử dụng từ 0 tới 100, giá mỗi số điện là 1000
// - Từ số điện 101 (tức là > 100), giá mỗi số điện là 1500

// import java.util.Scanner;
// public class Lab2 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.printf("Nhap vao so dien da dung :");
//         int so_dien = scanner.nextInt();
//         if (so_dien < 100) {
//             System.out.println("So tien phai tra (so dien <= 100 -> 1000/1 so) =" + so_dien * 1000);
//         }
//         else {
//             System.out.println("So tien phai tra (so tien > 100 -> 1500/1 so) =" + so_dien * 1500);
//         }
//         scanner.close();
//     }
// }


// Bài 4: Viết chương trình tổ chức menu:

// System.out.println(">> LỰA CHỌN TÍNH NĂNG <<");
// System.out.println("++ ----------------------------------------- ++");
// System.out.println("| 1. Giải phương trình bậc nhất |");
// System.out.println("| 2. Giải phương trình bậc hai |");
// System.out.println("| 3. Tính số tiền điện |");
// System.out.println("| 4. Kết thúc |");
// System.out.println("++ ------------------ ++");

import java.util.Scanner;
public class Lab2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select features for the program :");
        System.out.println("++ ---------------- ^");
        System.out.println("| 1 . ax + b = 0    |");
        System.out.println("| 2 . ax^2 + bx + c |");
        System.out.println("| 3 . Tien dien     |");
        System.out.println("| 4 . Exit          |");
        System.out.println("-------------------++");
        int option = scanner.nextInt();
        if (option == 1) {
            System.out.println("GIAI PHUONG TRINH BAC 1 !");
            System.out.printf("a = ");
            int a = scanner.nextInt();
            System.out.printf("b = ");
            int b = scanner.nextInt();
            if (a == 0 && b == 0){
                System.out.println("Phương trình vô số nghiệm.");
            }
            else if (a == 0 && b != 0){
                System.out.println("Phương trình vô nghiệm.");
            }
            else {
                float x;
                x = -(float) b / a;
                // x = -b / a (b = 10 a = 3 thực hiện phép chia lấy nguyên = -3 rồi gán cho x -> kq chưa đúng -3.3333)
                // x = - (float) b / a (thực hiện phép chia số thực kq --> -3.333 đr )
                System.out.println( "Nghiệm của phương trình là : " + x );
            }
        }

        else if (option == 2) {
            System.out.println("GIAI PHUONG TRINH BAC 2 !");
            int a;
            int b;
            int c;
            System.out.println("ax^2 + bx + c = 0");
            System.out.println("Enter a,b,c :");
            System.out.printf("a = ");
            a = scanner.nextInt();
            System.out.printf("b = ");
            b = scanner.nextInt();
            System.out.printf("c = ");
            c = scanner.nextInt();
            double delta;
            delta = (Math.pow(b, 2) - 4 * a * c);
            if (delta < 0 ){
                System.out.println("Phuong trinh vo nghiem");
            }
            else if (delta == 0){
                double x = (float)- b / (2*a);
                System.out.println("Nghiem kep : x = " + x);
            }
            else {
                double x1 = (- b + Math.sqrt(delta)) / (2 * a);
                double x2 = (- b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Phuong trinh 2 nghiem phan biet :");
                System.out.printf("x1 = " + x1);
                System.out.printf("   x2 = " + x2);
            }
        }
        else if (option == 3) {
            System.out.println("TINH TIEN DIEN");
            System.out.printf("Nhap vao so dien da dung :");
            int so_dien = scanner.nextInt();
            if (so_dien < 100) {
                System.out.println("So tien phai tra (so dien <= 100 -> 1000/1 so) =" + so_dien * 1000);
            }
            else {
                System.out.println("So tien phai tra (so dien > 100 -> 1500/1 so) =" + so_dien * 1500);
            
            }
        }
        else {
            System.out.println("Hava a good day");
            
        }
        scanner.close();
    }
}