    // public class Method {
//     public static void main(String[] args) {
//         int a = 4;
//         int b = 7;
//         int c = Math.min(a, b);
//         System.out.println("Max is : " + c);
//     }
// }
package javaBasic;
import java.util.Scanner;
public class Method {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("First Number :");
        int First_Number = scanner.nextInt();
        System.out.println("Second Number :");
        int Second_Number = scanner.nextInt();
        System.out.println("Max : " + Math.max(First_Number, Second_Number));
        scanner.close();
    }
}   

// https://www.w3schools.com/java/java_ref_math.asp

