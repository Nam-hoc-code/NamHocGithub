package javaBasic2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Cau1 {
    String hoten;
    String gioitinh;
    int tuoi;
    LocalDate ngaythiDate;
    int diemthi;

    public void thongtinsinvien() {
        Scanner sc = new Scanner(System.in);

        // Nhập tên
        System.out.print("Nhap ten: ");
        hoten = sc.nextLine();

        // Nhap gioi tinh
        while (true) {
            System.out.print("Nhap gioi tinh (Nam/Nu): ");
            gioitinh = sc.nextLine();
            if (gioitinh.equalsIgnoreCase("Nam") || gioitinh.equalsIgnoreCase("Nu")) {
                break;
            }
            else{
                System.out.println("Sai cu phap! Chi nhap Nam hoac Nu.");
            }
        }

        // Nhap tuoi
        while (true) {
            try {
                System.out.print("Nhap tuoi (18 - 40): ");
                tuoi = sc.nextInt();
                if (tuoi >= 18 && tuoi <= 40) {
                    break;
                }
                System.out.println("Tuoi khong hop le!");
            } catch (InputMismatchException e) {
                System.out.println("Sai kieu! Vui long nhap so nguyen.");
                sc.nextLine(); 
            }
        }

        // Nhap diem
        while (true) {
            try {
                System.out.print("Nhap diem (0 - 10): ");
                diemthi = sc.nextInt();
                if (diemthi >= 0 && diemthi <= 10) {
                    break;
                }
                System.out.println("Diem khong hop le!");
            } catch (InputMismatchException e) {
                System.out.println("Sai kieu! Vui long nhap so nguyen.");
                sc.nextLine();
            }
            
        }

        sc.nextLine(); 

        // Nhap ngay thi
        while (true) {
            try {
                System.out.print("Nhap ngay thi (dd-MM-yyyy): ");
                String ngaythi = sc.nextLine();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                ngaythiDate = LocalDate.parse(ngaythi, formatter);
                break;
            } catch (Exception e) {
                System.out.println("Nhap sai dinh dang! Thu lai.");
            }
        }
    }

    public void xeploai() {
        if (diemthi < 5)
            System.out.println("Xep loai: Yeu");
        else if (diemthi < 7)
            System.out.println("Xep loai: Trung binh");
        else if (diemthi < 8.5)
            System.out.println("Xep loai: Kha");
        else
            System.out.println("Xep loai: Gioi");
    }

    public void Xuat() {
        System.out.println("===== BANG DIEM =====");
        System.out.println("Ho ten     :" + hoten);
        System.out.println("Gioi tinh  : " + gioitinh);
        System.out.println("Tuoi       : " + tuoi);
        System.out.println("Ngay thi   : " + ngaythiDate);
        System.out.println("Diem thi   : " + diemthi);
        xeploai();
    }
}
