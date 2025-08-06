package Baitap;

public class Cuahang2 {
    public static void main(String[] args) {
        System.out.println("++ --------Menu------- ^");
        System.out.println("| 1. Milk tea     15.000 |");
        System.out.println("| 2. Cake         10.000 |");
        System.out.println("| 3. Orange juice 20.000 |");
        System.out.println("-----------------------++");
        System.out.println("Enter  your number dishes: ");
        Cuahang CH = new Cuahang();
        CH.nhapThongTinSanPham();
        CH.xuatHoadon();
    }
}
