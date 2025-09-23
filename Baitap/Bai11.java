package Baitap;
import java.util.Scanner;
public class Bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number convert to binary :");
        int number = sc.nextInt();

        int[] array = new int[100];
        int i = 0;
        while (number > 0) { 
            array[i] = number % 2;
            number = number / 2;
            i ++;
            
        }
        System.out.println(array.length - 1 );
        for ( int j = i - 1; j >= 0; j -- ) {
            System.out.print(array[j]);
        }

        // System.out.println(array);
        sc.close();
    } 
}
