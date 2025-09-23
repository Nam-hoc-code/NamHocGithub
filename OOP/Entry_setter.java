package OOP;
import java.util.Scanner;
public class Entry_setter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Setter_Getter s1 = new Setter_Getter();
        System.out.print("Enter your gpa: ");
        double gpa = sc.nextDouble();
        s1.setGPA(gpa);   
        System.out.println("GPA Student A: " + s1.getGPA()); 
    }

}
