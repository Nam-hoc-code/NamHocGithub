package TienDien;
import MyLibrary.MyTestInput;
public class BienLai {

    // Khái báo thuộc tính

    private KhachHang customer;
    private int chiSoCu;
    private int chiSoMoi;
    private float tienPhaiTra = 0 ;

    // Constructor

    public BienLai () {}; 
    public BienLai (KhachHang customer, int chiSoCu, int chiSoMoi, float tienPhaiTra) {
        this.customer = customer;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        this.tienPhaiTra = tienPhaiTra;
    }

    // setter 
    public void setKhachHang(KhachHang customer) {
        this.customer = customer;
    }
    
    public void setChiSoCu(int chiSoCu) {
        this.chiSoCu = chiSoCu;
    }

    public void setChiSoMoi(int chiSoMoi) {
        this.chiSoMoi = chiSoMoi;
    }

    // getter

    public String getKhachHang() {
        return customer.getHoTen();
    }

    public int getChiSoCu() {
        return chiSoCu;
    }

    public int getChiSoMoi() {
        return chiSoMoi;
    }

    // method nhập thông tin

    public void nhapThongTinBienLai(KhachHang i) {
        System.out.println("Thong tin khach hang : ");
        i.nhapThongTinKhachHang();
        System.out.println("Nhap chi so cu : ");
        chiSoCu = chiSoMoi;
        System.out.println("Nhap chi so moi : ");
        chiSoMoi = testInputInt(chiSoCu); 
    }

    // method print information customer

    public void inThongTin() {
        System.out.println("Chủ hộ : " + customer.getHoTen());
        System.out.println("Số nhà : " + customer.getSoNha());
        System.out.println("Mã số công tơ  : " +customer.getMaSoCongTo());
    }

    // method tính tiền điện phải trả 

    public void tinhTien() {
        int soDien = chiSoMoi - chiSoCu;
        float Gia = soDien * 850000;
        this.tienPhaiTra = Gia;
        inThongTin();
        System.out.println("Tiền bạn phải trả là " + Gia);
    }
}
