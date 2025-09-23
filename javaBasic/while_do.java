package javaBasic;
import java.util.Scanner;
public class while_do {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number n :");
        int n = sc.nextInt();
        do { // vẫn thực hiện khối code dù sai ít nhất 1 lần.
            System.out.println(n); 
            n += 1;
        } while (n <= 10 && n >= 0);
    }
}
