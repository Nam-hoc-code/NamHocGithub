package TienDien;

import java.util.Scanner;

import javaBasic2.test;

public class KhachHang {
    // Khai báo thuộc tính
    private String hoTen;
    private String soNha;
    private String maSoCongTo;

    // Constructor 
    public KhachHang() {};
    
    public KhachHang(String hoTen,String soNha,String maSoCongTo) {
        this.hoTen = hoTen;
        this.soNha = soNha;
        this.maSoCongTo = maSoCongTo;
    }

    // setter
    
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    
    public void setSoNha(String soNha) {
        this.soNha = soNha;
    }

    public void setMaSoCongTo(String maSoCongTo) {
        this.maSoCongTo = maSoCongTo;
    }

    // getter

    public String getHoTen() {
        return hoTen;
    }
    
    public String getSoNha() {
        return soNha;
    }

    public String getMaSoCongTo() {
        return maSoCongTo;
    }

    // Nhập thông tin

    public void nhapThongTinKhachHang() {
        System.out.println("Nhap thaong tin cua ho gia đinh : ");
        System.out.println("Ten ho : ");
        this.hoTen = testInputText();
        System.out.println("So nha : ");
        this.soNha = testInputText();
        System.out.println("Ma So Cong To : ");
        this.maSoCongTo = testInputText();
    }


    


}
