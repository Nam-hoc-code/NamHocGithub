package Basic_Java;

import java.util.Scanner;

public class Product_Lab4_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("San pham 1 :");
        Product_Lab4 product = new Product_Lab4("Laptop", 1200, 0.1);
        product.xuatThongTin();

        // Sản phẩm 2 :
        Product_Lab4 product_1 = new Product_Lab4();

        System.out.println("Nhap thong tin san pham :");

        System.out.print("Ten : ");

        String name = scanner.nextLine();
        product_1.nhapThongTin_Name(name);

        System.out.print("Gia : ");

        double price = scanner.nextDouble();
        product_1.nhapThongTin_Price(price);

        System.out.print("Thue : ");

        double tax = scanner.nextDouble();
        product_1.nhapThongTin_Tax(tax);
        
        product_1.xuatThongTin();
        
        // double taxAmount = product.getTaxPrice();
        // System.out.println("Tax amount: " + taxAmount);
    }
}
