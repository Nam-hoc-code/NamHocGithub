package OOP;

public class Cricle {
    private double radius; // Khái báo thuộc tính
    private String color;

    // constructor 
    public Cricle() {
        radius = 1.0;
        color = "Red";
    }

    // public Cricle(double r) {
    //     radius = r;
    //     color = "Red";
    // }

    public Cricle(double r, String c) {
        radius = r;
        color = c;
    }

    public Cricle(double radius){
        this.radius = radius;
    }
    // getter
    public String getColor (){
        return color;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return radius * radius * Math.pi;
    }

}
