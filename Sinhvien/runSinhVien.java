package Sinhvien;
import java.util.ArrayList;
import java.util.Scanner;

public class runSinhVien {
    public static void main(String[] args) {
        ArrayList<sinhVien> ds= new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        xulySinhVien sv = new xulySinhVien();        

        while (true) { 
            System.out.println("-----MENU-----");
            System.out.println("1. Entry array Student. ");
            System.out.println("2. Print array Student. ");
            System.out.println("3. Xep loai ");
            System.out.println("4. Sreach student (Gioi, Kha, TrungBinh, Yeu). ");
            System.out.println("0. Exit. ");

            System.out.print("Nhap vao section : ");
            int section = sc.nextInt();

            switch (section) {
                case 1 : sv.nhapDs_SinhVien(ds); break;

                case 2 : sv.xuatDs_Sinhvien(ds); break;

                case 3 : sv.xepLoai_Student(ds); break;

                case 4 : sv.sreach_StudentGrade(ds); break; 

                case 0 : 
                    System.out.println("Ket thuc chuong trinh");
                    System.exit(0);
                    break;


                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai. ");
                    break; 
            }            
        }
    }
}


