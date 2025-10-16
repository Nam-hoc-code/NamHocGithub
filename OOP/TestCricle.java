package OOP;
import java.util.Scanner;
public class TestCricle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Cricle c1 = new Cricle();
        // System.out.println("Color from Cricle 1 : " + c1.getColor());
        // System.out.println("Radius from Cricle 1 : " + c1.getRadius());
        // System.out.println("Area from Cricle 1 : " + c1.getArea());
        
        // System.out.print("Enter value for r :"); // Nhập dữ liệu 
        // double r = sc.nextDouble();

        // Cricle c2 = new Cricle(r); 
        // System.out.println("Color from Cricle 2 : " + c2.getColor());
        // System.out.println("Radius from Cricle 2 : " + c2.getRadius());
        // System.out.println("Area from Cricle 2 : " + c2.getArea());

        // System.out.print("Enter value for r :");  
        // r = sc.nextDouble();
        // System.out.print("Enter value for c :");
        // String c = sc.next();

        // Cricle c3 = new Cricle(r,c);
        
        // System.out.println("Color from Cricle 3 : " + c3.getColor());
        // System.out.println("Radius from Cricle 3 : " + c3.getRadius());
        // System.out.println("Area from Cricle 3 : " + c3.getArea());
        
        // double radius = 4.5;
        System.out.println("Nhập vào radius : ");
        // double radius = sc.nextDouble();
        Cricle c4 = new Cricle(sc.nextDouble());
        System.out.println(c4.getRadius());
    }

}
