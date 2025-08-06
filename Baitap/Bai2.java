// 2. Sum of Two Numbers
package Baitap;

import java.util.Scanner;

public class Bai2 {
    int Sum (int Number1,int Number2) {
        return Number1 + Number2;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap vao so :");
        int Number1 = scanner.nextInt();
        System.out.println("Nhap vao so :");
        int Number2 = scanner.nextInt();
        Bai2 Sum_number = new Bai2();
        System.out.println("Tong cua 2 chu so :" + Sum_number.Sum(Number1, Number2));
    scanner.close();    
    }
}

