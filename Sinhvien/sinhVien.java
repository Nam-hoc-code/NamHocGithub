package Sinhvien;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class sinhVien {
    // Thuộc tính
    String idSinhVien;
    String Hoten;
    LocalDate dateNgaySinh;
    String Gioitinh;
    float Diemthi;
    String Xeploai;

    Scanner sc = new Scanner(System.in);

    public String getIdSinhVien() {
        return idSinhVien;
    }

    public String getName() {
        return Hoten;
    }

    public float getDiemthi() {
        return Diemthi;
    }
public String test_ID_Student(ArrayList<sinhVien> ds) {
    Scanner sc = new Scanner(System.in);
    String idSinhVien;
    while (true) {
        try {
            System.out.print("Entry Student ID: ");
            idSinhVien = sc.nextLine().trim();

            if (idSinhVien.isEmpty()) {
                System.out.println("ID sinh vien must not be empty!");
                continue;
            }

            if (idSinhVien.length() != 5) {
                System.out.println("ID sinh vien phải đúng 5 ký tự!");
                continue;
            }

            boolean exist = false;
            for (int i = 0; i < ds.size(); i++) {
                String temp = ds.get(i).getIdSinhVien();
                if (temp.equalsIgnoreCase(idSinhVien)) {
                    exist = true;
                    break;
                }
            }

            if (exist) {
                System.out.println("ID Sinh Vien already exists. Try again!");
                continue;
            }

            return idSinhVien;

        } catch (Exception e) {
            System.out.println("Error! Please enter again.");
            sc.nextLine(); // clear buffer
        }
    }
}   

    public String testInput_Name() {
        String s = "";
        while (true) { 
            try {
                System.out.println("Entry your name : ");
                s = sc.nextLine();
                if (s.isEmpty()) {
                    System.out.println("Name must not empty");
                }
                else if (!s.matches("[\\p{L}\\s]+")){
                    System.out.println("Name not contain special characters");
                }
                else{
                    return s;
                }
            }
            catch (Exception e) {
                System.out.println("Found");
            }
            return s;            
        }
    }

    public LocalDate testInput_Date() {
        LocalDate dateNgaySinh = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        while (true) {
            try {
                System.out.print("Nhap ngay thi (dd-MM-yyyy): ");
                String ngayThi = sc.nextLine();

                dateNgaySinh = LocalDate.parse(ngayThi, formatter);
                break; // nếu parse thành công thì thoát vòng lặp
            } 
            catch (Exception e) {
                System.out.println("Nhap sai dinh dang! Thu lai (vd: 25-12-2024).");
            }
        }

        return dateNgaySinh;
    }
    public float testInput_Float() {
        float i;
        while (true) { 
            try {
                System.out.println("Entry grade : ");
                i = sc.nextFloat();
                if (i >= 0 && i <= 10) {
                    return i;
                }
                System.out.println("Entry again value input >= 0 and <= 10 !");
            }
            catch (InputMismatchException e) {
                System.out.println("Found type, Entry again please !");
                sc.nextLine();
            }
        }

    }

    public String testInput_Sex() {
        String s;
        while (true) { 
            System.out.print("Nhap gioi tinh (Nam/Nu): ");
            s = sc.nextLine();
            if (s.equalsIgnoreCase("Nam") || s.equalsIgnoreCase("Nu")) {
                break;
            }
            else{
                System.out.println("Found entry ! Entry value just 'Nam' or 'Nu'.");
            }
        }
        return s;
    }

    // method
    public String xepLoai(float Diemthi) {
        if (Diemthi  >= 8) {
            return "Gioi";
        }
        else if (Diemthi >= 6) {
            return "Kha";
        }
        else if (Diemthi >= 5) {
            return "TrungBinh";
        }
        else {
            return "Yeu";
        }
    }

    public void nhapSinhvien(ArrayList<sinhVien> ds) {
        this.idSinhVien = test_ID_Student(ds);
        this.Hoten = testInput_Name();
        this.dateNgaySinh = testInput_Date();
        this.Gioitinh = testInput_Sex();
        this.Diemthi = testInput_Float();
    }
    public void XuatSV(){
        System.out.println("Sinh vien : " + this.Hoten + ", Ngay Sinh : " + this.dateNgaySinh + ", Gioi Tinh : " + Gioitinh + ", Diem Thi : " + this.Diemthi + " Xep loai : " + this.Xeploai );
    }

}   
