package Baitap;
import java.util.Scanner;
public class Bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào số bạn muốn convert sang nhị phân :");
        int number = sc.nextInt();
        int array[] = new int[100];
        int i = 0;
        while (number > 0) { 
            array[i] = number % 2;
            number = number / 2;
        }
    }
}
