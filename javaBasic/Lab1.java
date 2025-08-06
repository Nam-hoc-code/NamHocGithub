package javaBasic;
// B1 : Viết chương trình nhập tên của sinh viên, điểm trung bình từ bàn phím :

// import java.util.Scanner;
// public class Lab1 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Name Student :");
//         String name = scanner.nextLine();
//         System.out.println("Student Point : ");
//         int point = scanner.nextInt();   
//         System.out.println("Student : " + name + "   point : " + point);
//         scanner.close();
//     }
// }


// B2 : Viết chương trình nhập từ bàn phím 2 cạnh của 1 hình chữ nhật
// Tính toán và in ra console:
// - chu vi hình chữ nhật
// - diện tích hình chữ nhật
// - cạnh nhỏ nhất của hình chữ nhật
// import java.util.Scanner;
// public class Lab1 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.println("Nhập chiều rộng của hcn :");
//         int width = scanner.nextInt();
//         System.out.println("Nhập chiều dài của hcn");
//         int length = scanner.nextInt();
//         System.out.println("Chu vi = " + (width + length)/2);
//         System.out.println("S = " + width * length);
//         System.out.println("Min = " + Math.min(width,length));
//         scanner.close();
//     }  
// }

// Bài 3: Viết chương trình nhập vào bàn phím cạnh của một khối lập phương.
// Tính và xuất ra thể tích của hình lập phương.
// Gợi ý:
// thể tích = cạnh x cạnh x cạnh = cạnh^3 = Math.pow(canh, 3)

import java.util.Scanner;
public class Lab1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào giá trị cạnh :");
        Float adge = scanner.nextFloat();
        System.out.println("Thể tích của hình lập phương là : " + Math.pow(adge, 3));
        scanner.close();
    }
}