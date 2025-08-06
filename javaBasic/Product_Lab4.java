package javaBasic;

public class Product_Lab4 {
    private String name;
    private double price;
    private double tax;
    // contructor
    public Product_Lab4 (){

    }
    public Product_Lab4(String name,double price,double tax){
        this.name = name;
        this.price = price;
        this.tax = tax;
    }

    // Xuất thông tin

    // ngoài class
    public String getName() {
        return this.name; 
    }
           
    public double getPrice() {
        return this.price; 
    }

    public double getTax() {
        return this.tax; 
    }

    public void xuatThongTin() { // trong class
        System.out.println("Name is : "+ this.name + ", Price is : " + this.price + ", Tax : " + (this.price*this.tax));
    }

    public double getTaxPrice(double price,double tax) {
        return price * tax;
    }

    public void nhapThongTin_Name(String name){
        this.name = name;
    }   

    public void nhapThongTin_Price(double price) {
        this.price = price;
    }

    public void nhapThongTin_Tax(double tax){
        this.tax = tax;
    }

}
