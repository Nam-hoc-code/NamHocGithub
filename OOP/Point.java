package OOP;
import java.lang.Math;
public class Point {
    private double x;
    private double y;
    // constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }
    // setter
    public void setX(double x){
        this.x = x;
    }
    public void setY(double y){
        this.y = y;
    }
    public void setXY(double x, double y){
        this.x = x; 
        this.y = y;
    }
    // getter
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    public double [] getXY() { 
        return new double[] {x,y};
    }
    // distance : tính khoảng cách hai điểm (căn bậc hai ((x1−x2)^2+(y1−y2)^2))
    public double distance(double x, double y){
        return Math.sqrt((this.x - x) * (this.x - x) + (this.y - y) * (this.y - y));
    }
    // tính khoảng cách từ tạo độ x,y -> x,y khác
    public double distance(Point another){
        return distance(another.getX(), another.getY());
    }

    public String toString() {
        return "Position X : " + x + " Y " + y ; 
    }
}
