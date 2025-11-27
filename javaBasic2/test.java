package javaBasic2;
import java.util.*;
public class test {
    static int Tong() {
        int a = 10;
        int b = 3;
        return a+b;
    }
    static int Tong(int a, int b) {
        return a+b;
    }
    static int Tong(int a) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(Tong());
        System.out.println(Tong(a,b));
        System.out.println(Tong(a));
    }
}
