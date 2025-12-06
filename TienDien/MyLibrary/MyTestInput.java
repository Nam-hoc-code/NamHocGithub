package MyLibrary;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyTestInput {

    public static boolean kiemTraSoNguyenDuong(int i) {
        return i > 0;
    }

    public static boolean kiemTraChuoiTen(String s) {
        String regex = "[A-Za-z\s]*";
        return s.matches(regex);
    }

    public static int nhapSoNguyenDuong(Scanner sc) {
        int i;
        while (true) {
            try {
                System.out.println("Nhap gia tri : ");
                i = sc.nextInt();
                sc.nextLine();
                if (kiemTraSoNguyenDuong(i)) {
                    return i;
                }
                System.out.println("Nhap lai so lon hon 0");
            } catch (InputMismatchException e) {
                System.out.println("Sai kieu, vui long nhap lai ");
                sc.nextLine();
            }
        }
    }

    public static String nhapChuoiTen(Scanner sc) {
        while (true) {
            try {
                System.out.println("Nhap chuoi : ");
                String s = sc.nextLine();

                if (kiemTraChuoiTen(s)) {
                    return s;
                }
                System.out.println("Vui long nhap ten khong co ki hieu dac biet");
            } catch (Exception e) {
                System.out.println("Du lieu nhap vao sai");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String result = nhapChuoiTen(sc);
        System.out.println("Kết quả: " + result);
        String s = "hjda hj";
        System.out.println(kiemTraChuoiTen(s));
    }
}
