package HW7678;
import java.util.Scanner;

public class nhap {
    private int sanPham;
    private int soLuong;
    private String diaChi;
    private int sdt;

    public nhap() {}

    public nhap(String diaChi, int sdt) {
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    public int tinhGia() {
        if (sanPham == 1) {
            return soLuong * 15000; // Milk tea
        } else if (sanPham == 2) {
            return soLuong * 10000; // Cake
        } else {
            return soLuong * 20000; // Orange juice
        }
    }

    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon san pham (1: Milk tea, 2: Cake, khac: Orange juice): ");
        sanPham = sc.nextInt();
        System.out.println("Nhap so luong: ");
        soLuong = sc.nextInt();
    }

    public void xuatHoaDon() {
        int tongGia = tinhGia();
        System.out.println("--------------------");
        System.out.println("Hoa don cua ban:");
        switch (sanPham) {
            case 1:
                System.out.println("San pham: Milk tea");
                break;
            case 2:
                System.out.println("San pham: Cake");
                break;
            default:
                System.out.println("San pham: Orange juice");
        }
        System.out.println("So luong: " + soLuong);
        System.out.println("Tong gia: " + tongGia + " VND");
    }

    public static void main(String[] args) {
        nhap ch = new nhap();
        ch.nhapThongTin();
        ch.tinhGia();
        ch.xuatHoaDon();
    }
}


