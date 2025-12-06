package TienDien;
import MyLibrary.MyTestInput;
import java.util.Scanner;
public class BienLai {
    Scanner sc = new Scanner(System.in);

    // Khái báo thuộc tính

    private KhachHang khachHang;
    private int chiSoCu = 0;
    private int chiSoMoi = 0;
    private double tienPhaiTra = 0 ;

    // Constructor

    public BienLai () {}; 

    public BienLai (KhachHang khachHang, int chiSoCu, int chiSoMoi,double tienPhaiTra) {
        this.khachHang = khachHang;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        this.tienPhaiTra = tienPhaiTra;
    }
    // BienLai KhachHang1 = new BienLai(nam, 4,5,4000);


    // setter 
    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }
    
    public void setChiSoCu(int chiSoCu) {
        this.chiSoCu = chiSoCu;
    }

    public void setChiSoMoi(int chiSoMoi) {
        this.chiSoMoi = chiSoMoi;
    }

    // getter

    public String getKhachHang() {
        return khachHang.getHoTen();
    }

    public int getChiSoCu() {
        return chiSoCu;
    }

    public int getChiSoMoi() {
        return chiSoMoi;
    }

    // method nhập thông tin

    public void nhapThongTinBienLai(KhachHang khachHang) {
        this.khachHang = khachHang;
        System.out.println("Thong tin khach hang : ");
        khachHang.nhapThongTinKhachHang(sc);
        chiSoCu = chiSoMoi;
        System.out.println("Chi so cu hien tai : " + chiSoCu);
        System.out.println("Nhap chi so moi : ");
        chiSoMoi = kienTraChiSoMoi(MyTestInput.nhapSoNguyenDuong(sc), chiSoCu);
    }


    // method print information customer

    public void inThongTin() {
        System.out.println("Chủ hộ : " + khachHang.getHoTen());
        System.out.println("Số nhà : " + khachHang.getSoNha());
        System.out.println("Mã số công tơ  : " + khachHang.getMaSoCongTo());
    }

    // method tính tiền điện phải trả 

    public String tinhTien() {
        int soDien = chiSoMoi - chiSoCu;
        double Gia = soDien * 850000;
        this.tienPhaiTra = Gia;
        inThongTin();
        return "Tien ban phai tra la " + String.format("%,.0f", Gia) + " VND";
        }


    // test 

    public int kienTraChiSoMoi(int chiSoMoi,int chiSoCu) {
        Scanner sc = new Scanner(System.in);
        while (true) { 
            if (chiSoMoi > chiSoCu) {
                System.out.println("Du lieu dau vao hop le");
                return chiSoMoi;
            }
            System.out.println("Nhap so lon hon chi so cu ");
            chiSoMoi = MyTestInput.nhapSoNguyenDuong(sc);
                        
        }

    }
    
}
