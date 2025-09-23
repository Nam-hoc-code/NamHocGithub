package Baitap;
import java.util.Scanner;
public class ptbac1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap he so a : ");
        float a = sc.nextFloat();
        System.out.print("Nhap he so b : ");
        float b = sc.nextFloat();
        if (a == 0 && b == 0 ) {
            System.out.println("Phưng trình vô nghiệm !");
        }
        else if (a != 0){
            System.out.println("Phương tình có 1 nghiệm : x = " + (-b/a));
        }
        else {
            System.out.println("Phương trình vô nghiệm");
        }sc.close();
    }


}
