package GT;
import java.util.Scanner;
// mô phỏng bằng vòng for 
public class Stack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String s2 = "";
        for (int i = s.length()-1; i >= 0; i --){
            s2 += s.charAt(i);
            // System.out.println(s.charAt(i));
        }
        // System.out.println(s2);
        for(int i = 0; i < s2.length(); i ++ ){
            System.out.print(s2.charAt(i));
        }
    }
}
// Sử dụng thư viện stack

// package GT;
// import java.util.Scanner;
// import java.util.Stack;

// public class StackDemo {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();

//         Stack<Character> stack = new Stack<>();

//         // Push từng ký tự vào stack
//         for (int i = 0; i < s.length(); i++) {
//             stack.push(s.charAt(i));
//         }

//         // Pop ra để in ngược lại
//         while (!stack.isEmpty()) {
//             System.out.print(stack.pop());
//         }
//     }
// }