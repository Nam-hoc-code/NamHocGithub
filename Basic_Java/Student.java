package Basic_Java;
import java.util.Scanner;

public class Student {

    private String name; 
    private int age;
    private int point; // private chỉ chia sẻ trong class (cần tạo một function khi để lấy sang class khác)

    public Student () {
    } // contructor mặc định. 

    public Student (String name,int age,int point) {
        this.name = name;
        this.age = age;
        this.point= point;
    } // contructor 

    public String getName() {
        return this.name;
    }
    
    public int getAge () {
        return this.age;
    }
    public int getPoint(){
        return this.point;
    }

    public void setName(String name) {
        this.name = name;
    }
    // method
    String learn_java() {
        return ("Study java !");
    }
    //public static  String learn_java() {
    //    return("study java !"); 
    // static method không cần tạo đối tượng (không cần gọi contructor) 

    int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Diem mon 1 :");
        int a = scanner.nextInt();
        System.out.printf("Diem mon 2 :");
        int b = scanner.nextInt();
        Student tongdiem = new Student(); // contructor
        System.out.println("Tong diem 2 mon :" + tongdiem.sum(a, b));

        // Student st1 = new Student(); 
        // st1.name = "Nam";
        // st1.age = 19;
        // st1.point = 8;
        // System.out.println("Student with name "+st1.name+"; age : "+ st1.age+"; point : "+ st1.point);

            

        Student st2 = new Student("Nam",19,8); // gọi cái thứ 2
            System.out.println("Name is " + st2.name + ", age: " + st2.age + ", point: " + st2.point);

        
        Student learn = new Student(); // không truyển dữ liệu sẽ gọi contructor mặc định
            String print = learn.learn_java();
            System.out.println("QC : " + print);  

        scanner.close();
    }
}
