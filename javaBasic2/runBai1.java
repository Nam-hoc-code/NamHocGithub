package javaBasic2;
import java.util.*;
public class runBai1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        bai1 b1 = new bai1();
        

        while (true) { 
            System.out.println("-----MENU-----");
            System.out.println("1. Tong cua co chu so nguyen trong mot so. ");
            System.out.println("2. Tim so nguoc cua so nhap vao ( trat tu ky tu ). ");
            System.out.println("3. Perfect number. ");
            System.out.println("4. Prime number. ");
            System.out.println("5. Uoc chung lon nhat. ");
            System.out.println("6. Max - Min. ");
            System.out.println("0. Exit. ");

            System.out.print("Nhap vao section : ");
            int section = sc.nextInt();

            switch (section) {
                case 1 : b1.sum_int(); break;

                case 2 : b1.reverse_int(); break;

                case 3 : b1.isPerfect(); break;

                case 4 : b1.isPrime(); break;

                case 5 : b1.uoc_chung(); break;

                case 6 : b1.maxmin(); break;


                case 0 : 
                    System.out.println("Ket thuc chuong trinh");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai. ");
                    break; 
            }            
        }


        // b1.sum_int(i);

        // b1.reverse_int(i);

        // b1.isPerfect(i);

        // b1.isPrime(i);

        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // b1.uoc_chung(a,b);

        // b1.maxmin(i);
    }
}
