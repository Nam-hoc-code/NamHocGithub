package javaBasic2;
import java.util.*;
public class runBai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bai2 b2 = new bai2();
        int[] arr = null;


        while (true) { 
            System.out.println("-----MENU-----");
            System.out.println("1. Entry value array. ");
            System.out.println("2. Print array. ");
            System.out.println("3. Sort array. ");
            System.out.println("4. Insert array. ");
            System.out.println("5. Mix arrray. ");
            System.out.println("6. Avg_arr. ");
            System.out.println("0. Exit. ");

            System.out.print("Nhap vao section : ");
            int section = sc.nextInt();

            switch (section) {
                case 1 : arr = b2.entry_Array(arr); break;

                case 2 : b2.print_Array(arr); break;

                case 3 : b2.sort_Array(arr); break;

                case 4 : arr = b2.insert_Array(arr); break;

                case 5 : arr = b2.mix_Array(arr); break;

                case 6 : b2.Avg_arr(arr); break;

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
