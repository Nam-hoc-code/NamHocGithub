package Baitap;
import java.util.Scanner;
import java.util.Stack;
public class Stack_Binary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int s = sc.nextInt();
        // int a;
        Stack<Integer> stack = new Stack<>();
        // while (s != 0){
        //     a = s % 2;
        //     stack.push(a);
        //     s = s / 2;
        // }

        // while (!stack.isEmpty()){
        //     System.out.print(stack.pop());
        // }
        // sc.close();
        for (int i  = 0; i < 5; i ++){
            stack.push(i);
        }
        System.out.println(stack.pop());
        String name = "Nam";
        System.out.println(name[1]);
    }
}
