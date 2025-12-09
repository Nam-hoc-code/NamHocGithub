package TienDien;
import MyLibrary.MyTestInput;
import java.util.*;


public class KhachHang {
    // Khai báo thuộc tính
    private String hoTen;
    private int soNha;
    private int maSoCongTo;

    // Constructor 
    public KhachHang() {};
    
    public KhachHang(String hoTen,int soNha,int maSoCongTo) {
        this.hoTen = hoTen;
        this.soNha = soNha;
        this.maSoCongTo = maSoCongTo;
    }

    // setter
    
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    
    public void setSoNha(int soNha) {
        this.soNha = soNha;
    }

    public void setMaSoCongTo(int maSoCongTo) {
        this.maSoCongTo = maSoCongTo;
    }

    // getter

    public String getHoTen() {
        return hoTen;
    }
    
    public int getSoNha() {
        return soNha;
    }

    public int getMaSoCongTo() {
        return maSoCongTo;
    }

    // Nhập thông tin

    public void nhapThongTinKhachHang(Scanner sc) {
        System.out.println("Nhap thong tin cua ho gia đinh : ");
        System.out.println("Ten ho : ");
        this.hoTen = MyTestInput.nhapChuoiTen(sc);
        System.out.println("So nha : ");
        this.soNha = MyTestInput.nhapSoNguyenDuong(sc);
        System.out.println("Ma So Cong To : ");
        this.maSoCongTo = MyTestInput.nhapSoNguyenDuong(sc);
    }


    


}
