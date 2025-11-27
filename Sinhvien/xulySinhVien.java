package Sinhvien;
import java.util.*;


public class xulySinhVien {

public int test_input() {
        Scanner sc = new Scanner(System.in);
        int i;
        while (true) { 
            try {
                System.out.println("Entry number : ");
                i = sc.nextInt();
                if (i > 0) {
                    return i;
                }
                System.out.println("Nhap lai so > 0 ");                
            }
            catch (InputMismatchException e) {
                System.out.println("Sai kieu, vui long nhap lai");
                sc.nextLine();
            }        
        }
    }



    public void nhapDs_SinhVien(ArrayList<sinhVien> ds) {
        System.out.println("Entry so luong Student : ");
        int sl = test_input();
        for ( int i = 0; i < sl; i ++ ) {
            sinhVien sv = new sinhVien();
            sv.nhapSinhvien(ds);
            ds.add(sv);
        }
    }

public void xuatDs_Sinhvien(ArrayList<sinhVien> ds) {
        if (ds.isEmpty()) {
            System.out.println("Danh sach trong.");
        }
        else {
            System.out.println("Danh sach sinh vien : ");

            for (int i = 0; i < ds.size(); i ++) {
                System.out.println("Sinh viên thứ " + i + 1);
                ds.get(i).XuatSV();
            }
        }
    }

public void xepLoai_Student(ArrayList<sinhVien> ds) {
        for (sinhVien sv : ds) {
            float diem = sv.getDiemthi();
            String loai = sv.xepLoai(diem);

            System.out.println("Ten : " + sv.getName() +  " Xep loai : " + loai);
        }
    }

public void sreach_StudentGrade(ArrayList<sinhVien> ds) {
    Scanner sc = new Scanner(System.in);
    String loai;
    while (true) { 
        try {
            System.out.println("Nhap xep hang ban muon tim : ");
            loai = sc.nextLine();
            if (loai.equalsIgnoreCase("Gioi") || loai.equalsIgnoreCase("Kha") || loai.equalsIgnoreCase("Trung Binh") || loai.equalsIgnoreCase("Yeu")) {
                for (sinhVien sv : ds) {
                    float diem = sv.getDiemthi();
                    String test = sv.xepLoai(diem);
                    if (test.equalsIgnoreCase(loai)) {
                        System.out.println("Sinh vien xep loai "+ loai + " : " + sv.getName());
                    }
                }
                break;
            }
            else {
                System.out.println("Loai xep hang khong hop le, vui long nhap lai!");
            }
        } catch (Exception e) {
            System.out.println("Found !, Nhap lai");
        }
    }
}




}