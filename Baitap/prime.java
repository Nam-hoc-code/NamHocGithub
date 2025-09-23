package Baitap;

import java.util.Scanner;

public class prime {
    public static void main (String[] args){
        Scanner sc = new  Scanner(System.in);
        System.out.print("n : ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i ++){
            System.out.print((i+1) +" : ");
            a[i] = sc.nextInt();
        }
        
        boolean answer = true;
        for (int i = 0; i < n; i ++){
            if (a[i] <= 1){
                continue;
            }
            for (int j = 2; j <= Math.sqrt(a[i]); j++){
                if (a[i] % j == 0){
                    answer = false;
                    break;
                }
            }
            if (answer == true) {
                System.out.print(a[i] + " ");
            }
            answer = true;
        }
    }
}




