package OOP;
public class Entry_point {
    public static void main(String[] args) {
        Point p1 = new Point(2.3,4.5);
        Point p2 = new Point(2.4,3.4);
        System.out.println(p1.distance(p2));
        System.out.println(p1.distance(0,0));
    }


}
