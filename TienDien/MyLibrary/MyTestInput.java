package MyLibrary;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyTestInput {

    public static boolean isValidInteger(int i) {
        return i > 0;
    }

    public static boolean isValidName(String s) {
        String regex = "[A-Za-z\s]*";
        return s.matches(regex);
    }

    public static int inputInteger(Scanner sc) {
        int i;
        while (true) {
            try {
                System.out.println("Entry value : ");
                i = sc.nextInt();
                sc.nextLine();
                if (isValidInteger(i)) {
                    return i;
                }
                System.out.println("Nhap lai so lon hon 0");
            } catch (InputMismatchException e) {
                System.out.println("Sai kieu, vui long nhap lai ");
                sc.nextLine();
            }
        }
    }

    public static String inputString(Scanner sc) {
        while (true) {
            try {
                System.out.println("Entry string : ");
                String s = sc.nextLine();

                if (isValidName(s)) {
                    return s;
                }
                System.out.println("Vui long nhap ten khong co ki hieu dac biet");
            } catch (Exception e) {
                System.out.println("Du lieu nhap vao sai");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String result = inputString(sc);
        System.out.println("Kết quả: " + result);
        String s = "hjda hj";
        System.out.println(isValidName(s));
    }
}
