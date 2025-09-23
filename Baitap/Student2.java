package Baitap;

import java.util.Scanner;

public class Student2 {

    private String name;
    private int age;

    public Student2(){
    }
    
    public void getInformation(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        name = sc.nextLine();
        System.out.print("Enter your age : ");
        age = sc.nextInt();
    }
    public void display(){
        System.out.print("Name : " + name);
        System.out.print("Age : " + age);
    }
}
