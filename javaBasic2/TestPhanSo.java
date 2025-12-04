package javaBasic2;

public class TestPhanSo {
    public static void main(String[] args) {
        Phanso a = new Phanso(3,4);
        Phanso b = new Phanso(5,5);
        Phanso newPS = new Phanso();

        System.out.println(b.reduceFractions(b));   
        
        newPS  =  a.plusFractions(b);
        System.out.println(newPS.reduceFractions(newPS));

        System.out.println(isValid);
    }

}
