package javaBasic2;
import java.util.*;
public class Phanso {
    // Thuộc tính 
    private int tuso;
    private int mauso;
    // Constructor.
    public Phanso() {};
    public Phanso(int ts,int ms) {
        this.tuso = ts;
        this.mauso = ms;
    };
    // Phương thức setter/getter 
    public int getTuso() {
        return tuso;
    }
    public int getMauso() {
        return mauso;
    }
    public void setTuso(int tuso) {
        this.tuso = tuso;
    }
    public void setMauso(int mauso) {
        this.mauso = mauso;
    }
    // Phương thức test đầu vào
    public int testInput() {
        Scanner sc = new Scanner(System.in); 
        while (true) {
            try {
                int i = sc.nextInt();
                if (i != 0) {
                    return i;
                }
                System.out.println("Value input must > 10");
            } 
            catch (InputMismatchException e) {
                System.out.println("Found type, entry again please !");
                sc.nextLine();
            }
        } 
    }
    // Phương thức nhập phân số
    public void inputFraction() {

    System.out.print("Nhập tử số: ");
    this.tuso = testInput();

    System.out.print("Nhập phân số: ");
    this.mauso = testInput();
    }

    // Phương thức rút gọn phân số
    public Phanso reduceFractions(Phanso a) {
        int tuso = a.getTuso();
        int mauso = a.getMauso();

        int Ucln = Ucln(Math.abs(tuso), Math.abs(mauso));

        tuso /= Ucln;
        mauso /= Ucln;

        if (mauso < 0) {
            tuso = tuso * -1;
            mauso = mauso * -1;
        }

        return new Phanso(tuso,mauso);
    }


    // Phương thức tìm USCLN của tử sô và mẫu số.
    public int Ucln(int a, int b) {
        while (b != 0) { // thuật toán Euclid 
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }


    // Phương thức cộng trừ nhân chia hai phân số.
    public Phanso plusFractions(Phanso b) {
        int tusoNew = this.tuso * b.tuso + b.tuso * this.mauso;
        int mausoNew = this.mauso * b.mauso;
        return new Phanso(tusoNew,mausoNew);
    }

    public Phanso subtractionFractions(Phanso b) {
        int tusoNew = this.tuso * b.tuso - b.tuso * this.mauso;
        int mausoNew = this.mauso * b.mauso;
        return new Phanso(tusoNew,mausoNew);
    }

    public Phanso multiplicationFractions(Phanso b) {
        int tusoNew = this.tuso *  b.tuso;
        int mausoNew = this.mauso * b.mauso;
        return new Phanso(tusoNew,mausoNew);
    }

    public Phanso divisionFractions(Phanso b) {
        int tusoNew = this.tuso *  b.mauso;
        int mausoNew = this.mauso * b.tuso;
        return new Phanso(tusoNew,mausoNew);
    }

    public String toString() { // định dạng kiểu trả về
        return tuso + " / " + mauso;
    }
}
