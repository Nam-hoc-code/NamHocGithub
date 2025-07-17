package Basic_Java;
import java.util.Scanner;
public class Student2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student st = new Student("TH",7,7);

        System.out.printf("Enter your name : ");
        String name = scanner.nextLine();
        st.setName(name);

        System.out.println("Name is " + st.getName() + ", age is " + st.getAge() + " point is " + st.getPoint()); // name, age, point ở class Student kiểu PRIVATE nên chỉ được lấy dữ liệu bằng function getName, Age, Point.
    }
}
