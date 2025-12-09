package TienDien;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        KhachHang khachHang1 = new KhachHang();
        // khachHang1.nhapThongTinKhachHang(sc); // bắt buộc phải nhập trước khi tính tiền

        BienLai bienLai1 = new BienLai();
        bienLai1.nhapThongTinBienLai(khachHang1);

        System.out.println(bienLai1.tinhTien());

    }
}
