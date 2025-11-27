package javaBasic;
import java.util.Scanner;
public class testCricle_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // giá trị mặc đinh
        Circle_2 c1 = new Circle_2();
        System.out.printf("Area : %.2f%n", c1.getArea());
        System.out.printf("Circumference : %.2f%n", c1.getCircumference());
        System.out.println(c1.toString());
        System.out.print("Enter radius : ");
        c1.setRadius(sc.nextDouble());
        System.out.println("Area : " + c1.getArea());
        System.out.printf("Circumference : ", c1.getCircumference());
        // System.out.println(c1.getRadius());
        // System.out.println(c1.getColor());

        Circle_2 c2 = new Circle_2(10.0, "green");
        System.out.println(c2.toString());
        System.out.printf("Area : %.2f%n" , c2.getArea());
        System.out.printf("Circumference : %.2f%n" , c2.getCircumference());


        
    }
}
