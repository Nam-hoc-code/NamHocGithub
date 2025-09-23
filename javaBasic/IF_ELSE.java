package javaBasic;

// import java.util.Scanner;

// public class IF_ELSE {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.printf("Enter your point :");
//         int point = scanner.nextInt();
//         if(point >= 5) {
//                 System.out.println("Congratulation, you pass");
//         }else {
//             System.out.println("Failed, ");
//         }
//         scanner.close();

//     }

// }

// Bài tập: Viết chương trình tính thuế
// Viết chương trình cho phép nhập vào số tiền thuế (đơn vị là triệu đồng), và in ra kết quả:
// - dưới 10M: không đóng thuế
// - từ 10M tới 15M: thuế 10%
// - từ 15 tới 30M : thuế 20%
// - trên 30M: thuế 50%
// Ví dụ: nhập vào 25M -> in ra kết quả "thuế 20%"
import java.util.Scanner;

public class IF_ELSE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Nhập vào số tiền thu nhập của bạn (đơn vị triệu đồng) : ");
        int a = scanner.nextInt();
        if (a < 10000000) {
            System.out.println("Không đóng thuế ");
        }
        else if (a >= 10000000 && a <= 15000000 ){
            System.out.println("Thuế 10 % : " + a * 0.1);
        }
        else if (a >= 15000000 && a <= 30000000){
            System.out.println("Thuế 20 % : " + a * 0.2);
        }
        else{
            System.out.println("Thuế 30 % :" + a * 0.5);
        }
        scanner.close();
    }
}
// --Tenten
// So sánh hai chuỗi dùng: string_a.equal(string_b)