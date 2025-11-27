package OOP;

import java.util.*;
public class Entry_point {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 
        Point p1 = new Point(2.3,4.5);
        System.out.print("Entry x : ");
        double x = sc.nextDouble();
        System.out.print("Entry y : ");
        double y = sc.nextDouble();

        System.out.println(p1.distance(x,y));

        // 
        System.out.print("Entry x : ");
        double x1 = sc.nextDouble();
        System.out.print("Entry y : ");
        double y1 = sc.nextDouble();

        Point p3 = new Point(x1,y1);
        System.out.println(p1.distance(p3));
        System.out.print("Position : " + p1.getXY() + " to " + p3.getXY() + " is " + p1.distance(p3));
        // System.out.println(p1.distance(0,0));
    }


}
