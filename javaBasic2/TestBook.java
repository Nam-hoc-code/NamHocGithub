package javaBasic2;

import java.util.*;


public class TestBook {
    public void In2(Book a) {
        System.out.println("Tieu de : " + a.getTieuDe() + " gie bia : " + a.getGiaBia() );
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book b1 = new Book("Nha gia kim", 200);
        b1.printInformation();

        Book b2 = new Book();
        System.out.println("Nhap Tieu De : ");
        String td = sc.nextLine();
        b2.setTieuDe(td);
        System.out.println("Nhap Gia Bia : ");
        int gb = sc.nextInt();
        b2.setGiaBia(gb);

        b2.printInformation();    

        TestBook b3 = new TestBook();
        b3.In2(b2);
    }
}
