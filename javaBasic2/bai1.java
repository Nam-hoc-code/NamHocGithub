package javaBasic2;
import java.util.*;
public class bai1 {

    // xử lý đầu vào
    public int test_input() {
        Scanner sc = new Scanner(System.in);
        int i;
        while (true) {
            try {
                System.out.print("Entry number : ");
                i = sc.nextInt();                
                if (i > 0) {
                    return i;
                }
                System.out.println(" Nhap lai so > 1 ");
            } 
            catch (InputMismatchException e){
                System.out.println("Sai kieu ! Vui long nhap so nguyen !");
                sc.nextLine();
            }
        }
    }

    // viết hàm xử lý tổng các chữ số nguyên vd : 1991 -> sum = 20    
    public void sum_int() {
        int i = test_input();
        
        int sum = 0;
        while (i > 0){
            int n = i % 10;
            sum += n;
            i = i / 10;
        }
        System.out.println("Sum : " + sum);
    }

    // Viết hàm tìm chữ số ngược lại 
    public void reverse_int () {
        int i = test_input();
        String str_number = Integer.toString(i);
        String n = "" ;
        for (int counter = str_number.length()-1; counter >= 0; counter --){
            // n = n + str_number.charAt(counter);
            n += str_number.charAt(counter);
        }
        int int_str = Integer.parseInt(n);

        System.out.println("Reverse_int : "+int_str);
    }

    // Perfect number
    public void isPerfect () {
        int i = test_input();
        int sum = 0;
        for (int counter = 1; counter < i; counter ++) {
            if (i % counter == 0) {
                sum += counter;
            }
            if (sum > i) {
                break;
            }
        }
        if (sum == i) {
            System.out.println(i + "Perfect number ");
        }
        else {
            System.out.println(i + " Not perfect number ");
        }
    }

    // Số nguyên tố (prime)
    public void isPrime() {
        int i = test_input();
        boolean test = true;
        if (i < 2) {
            System.out.println(" Not prime ");
        }
        else {
            for (int counter = 2; counter < i; counter ++) {
                if (i % counter == 0){
                    test = false;
                    break;
                }
            }
        }
        System.out.println(i + " is prime : " + test);
    }


    public void uoc_chung() {
        int a = test_input();
        int b = test_input();
        int target = (a >= b) ? a : b;
        int result  = 0;
        for (int counter = 1; counter < target; counter ++) {
            if (a % counter == 0 && b % counter  == 0){
                if (counter > result){
                    result = counter;
                }
            }
        }
        System.out.println(result);
    }
    
    public void maxmin() {
        int i = test_input();
        int value_curent = i % 10; // biến nhận giá giá trị để xát
        i = i / 10; // cập nhật i
        
        int max = value_curent;
        int min = value_curent;
        while (i > 0) {
            value_curent = i % 10;
            if (max < value_curent) {
                max = value_curent;
            }
            if (min > value_curent) {
                min = value_curent;
            }
            i = i / 10;
        }
        System.out.println("Max : " + max);
        System.out.println(" Min : " + min);
    }


    // public void factor() {
    //         i = cs.nextInt();
    // }
    
}
