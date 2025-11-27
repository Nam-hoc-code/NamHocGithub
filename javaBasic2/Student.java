package javaBasic2;
import java.util.Scanner;
public class Student {

    public static void Information() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entry ma hs : ");
        String mahs = sc.nextLine();

        System.out.print("Entry name : ");
        String name = sc.nextLine();

        System.out.print("Entry nam sinh : ");
        String year = sc.nextLine();

        System.out.print("Entry grade : ");
        float grade = sc.nextFloat();

        sc.nextLine();

        System.out.print("Entry address : ");
        String address = sc.nextLine();
        
        // sc.nextLine();

        // print
        System.out.println("Name : " + mahs);
        System.out.println("Grade : " + name);
        System.out.println("Sex : " + year);
        System.out.println("Email : " + grade);
        System.out.println("Address : " + address);

        sc.close();
    }

    public static void Grade() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Diem Hoa : ");
        float Hoa = sc.nextFloat();
        
        System.out.print("Diem Toan : ");
        float Toan = sc.nextFloat();

        System.out.print("Diem Ly : ");
        float Ly = sc.nextFloat();

        System.out.print("Diem trung binh : " + (Hoa + Ly + Toan) / 3);

        sc.close();
    }
    public static void main(String[] args) {
        Information();
        Grade();
    }
}
