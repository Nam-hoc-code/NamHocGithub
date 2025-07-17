// 1. Hello and Name Printer
package Baitap;

import java.util.Scanner;

public class Bai_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào tên của bạn :");
        String name = scanner.nextLine();
        System.out.println("Hello");  
        System.out.println(name); 
    scanner.close();
    }
}