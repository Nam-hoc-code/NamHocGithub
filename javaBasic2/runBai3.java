package javaBasic2;
import java.util.*;
public class runBai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Nhap so luong SV : ");
        int n = sc.nextInt();
        
        String[] hoTen = new String[n];
        int[] diemThi = new int[n];

        bai3 b3 = new bai3();

        while (true) {
            System.out.println("-----MENU-----");
            System.out.println("1. Entry value list Student. ");
            System.out.println("2. Print list Student. ");
            System.out.println("3. Sum of list Student. ");
            System.out.println("4. Sort list Student. ");
            System.out.println("5. Search Student Name");
            System.out.println("6. Search student gradef");
            System.out.println("0. Exit. ");

            System.out.print("Nhap vao section : ");
            int section = sc.nextInt();
            sc.nextLine();
        
            switch (section) {
                case 1: b3.entry_Sinhvien(hoTen, diemThi);
                        break;
                case 2: b3.print_List(hoTen, diemThi); 
                        break;
                case 3: b3.sumOfStudent(hoTen, diemThi);
                        break;
                case 4: b3.print_SortStudent(hoTen, diemThi); 
                        break;
                case 5: b3.searchName(hoTen, diemThi);
                        break;
                case 6: b3.searchGrade(hoTen, diemThi); 
                        break;
                case 0: System.out.println("End Program");
                        System.exit(0);
                        break;
                default: 
                        System.out.println("Your choose not exist. ");
                        break;
            }
        }
    }
}
