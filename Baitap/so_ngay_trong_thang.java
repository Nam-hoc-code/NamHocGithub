package Baitap;

import java.util.Scanner;

public class so_ngay_trong_thang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap thang :");
        int thang = sc.nextInt();
        System.out.print("Nhap nam :");
        int nam = sc.nextInt();
        if (thang == 2 && (nam % 4 == 0 && nam % 100 == 0) || nam % 400 == 0  )  {
            System.out.println("Tháng " + thang + " Năm " + nam + " có 29 ngày. ");
        }
        else if (thang == 2) {
            System.out.println("Tháng " + thang + " Năm " + nam + " có 28 ngày. ");
        }
        else if (thang == 4 || thang == 6 || thang == 9 || thang == 11 ) {
            System.out.println("Tháng " + thang + " Năm " + nam + " có 30 ngày. ");
        }
        else {
            System.out.println("Tháng " + thang + " Năm " + nam + " có 31 ngày. ");
        }
        sc.close();
    }
}
