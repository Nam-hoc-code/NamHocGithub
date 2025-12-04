package AnToanThucPham;

import MyLibrary.MyTestInput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class ThucPham {
    // Thuộc tính
    private final String maHang;      // không cho sửa, final
    private String tenHang;
    private double donGia;
    private LocalDate ngaySanXuat;
    private LocalDate ngayHetHan;

    // Constructor
    public ThucPham(String maHang, String tenHang, double donGia, LocalDate ngaySanXuat, LocalDate ngayHetHan) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.donGia = donGia;
        this.ngaySanXuat = ngaySanXuat;
        this.ngayHetHan = ngayHetHan;
    }

    public ThucPham() {
        this.maHang = ""; // tạo mặc định, sau này có thể sửa thành nhập từ bàn phím
    }

    // Getter
    public String getMaHang() {
        return maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public double getDonGia() {
        return donGia;
    }

    public LocalDate getNgaySanXuat() {
        return ngaySanXuat;
    }

    public LocalDate getNgayHetHan() {
        return ngayHetHan;
    }

    // Setter
    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setNgaySanXuat(LocalDate ngaySanXuat) {
        this.ngaySanXuat = ngaySanXuat;
    }

    public void setNgayHetHan(LocalDate ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    // Nhập thông tin từ bàn phím
    public void nhapThongTinThucPham(Scanner sc) {
        System.out.println("Nhap ma hang: ");
        String inputMa = MyTestInput.inputString(sc);

        System.out.println("Nhap ten hang: ");
        setTenHang(MyTestInput.inputString(sc));

        System.out.println("Nhap don gia: ");
        setDonGia(MyTestInput.inputDouble(sc));

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("Nhap ngay san xuat (yyyy-MM-dd): ");
        setNgaySanXuat(LocalDate.parse(MyTestInput.inputDate(sc), dtf));

        System.out.println("Nhap ngay het han (yyyy-MM-dd): ");
        setNgayHetHan(LocalDate.parse(MyTestInput.inputDate(sc), dtf));
    }
}
