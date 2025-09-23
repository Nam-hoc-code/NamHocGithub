package OOP;

import java.util.Scanner;

public class Cuahang {
    private int sanPham;
    private int soLuong;
    // private String diaChi;
    // private int Sdt;
    
    public Cuahang (){
    }
    // public Cuahang (String diaChi, int Sdt) {
    //     this.diaChi = diaChi;
    //     this.Sdt = Sdt;
    // }
    public void nhapThongTinSanPham (){
        Scanner sc = new Scanner(System.in);
        System.out.print("Xin chào Hãy nhập sản phẩm bạn muốn mua (số 1-3) : ");
        sanPham = sc.nextInt();
        System.out.print("Xin chào Hãy nhập số sản phẩm bạn muốn mua : ");
        soLuong = sc.nextInt();
        sc.close();
    }
    // public void nhapThongTinCaNhan(){
    //     Scanner sc1 = new Scanner(System.in);
    //     System.out.println("Thông tin cá nhân đang trống :");
    //     System.out.println("Vui lòng nhập địa chỉ : ");
    //     diaChi = sc1.next();
    //     System.out.println("Vui lòng nhập số điện thoại ");
    //     Sdt = sc1.nextInt();

    // }
    public int tinhGia () {

        if (sanPham == 1) {
            return soLuong*15000; // Milk tea
        }   
        else if (sanPham == 2) {
            return soLuong*10000; // Cake
        }
        else  {
            return soLuong*20000; // orange juice
        }
    }

    public void xuatHoadon () {
        int tongGia = tinhGia();
        System.out.println("--------------------");
        System.out.println("Hoa don cua ban :");
        if (sanPham == 1) {
            System.out.println("San pham : Milk tea");
        }
        else if (sanPham == 2) {
            System.out.println("San pham : Cake");
        }
        else {
            System.out.println("San pham : Orange juice");
        }
        System.out.println("So luong : " + soLuong);
        System.out.println("Tong gia : "+ tongGia + "VND" );
    }

}