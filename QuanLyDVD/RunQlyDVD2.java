package QuanLyDVD;

import java.util.ArrayList;
import java.util.Scanner;

public class RunQlyDVD2 {
    public static void main(String[] args) {
        ArrayList<DVD> ds= new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        QuanlyDVD Ql = new QuanlyDVD();        

        while (true) { 
            System.out.println("-----MENU-----");
            System.out.println("1. Entry DVD. ");
            System.out.println("2. Print ALL  ");
            System.out.println("3. Calculate the number of DVD.");
            System.out.println("4. Arrange by Name of CD");
            System.out.println("0. Search and print CD by Name Singer . ");

            System.out.print("Nhap vao section : ");
            int section = sc.nextInt();

            switch (section) {
                case 1 : Ql.nhapDs_DVD(ds); break;

                case 2 : Ql.xuatDs_DVD(ds); break;

                case 3 : Ql.Print_numberof_songs(ds); break;

                case 4 : Ql.Searchsongfromsinger(ds); break; 

                case 0 : 
                    System.out.println("Ket thuc chuong trinh");
                    System.exit(0);
                    break;


                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai. ");
                    break; 
            }            
        }
    }
}


