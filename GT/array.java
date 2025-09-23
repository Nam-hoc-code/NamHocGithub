package GT;

import java.util.Scanner;
public class array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of array :");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Nhap vao gia tri muon thay :");
        int k = sc.nextInt();
        System.out.println("Nhap vao vi tri muon thay :");
        int x = sc.nextInt();
        for (int i = 0; i < a.length; i ++){
            System.out.println("Nhap vao gia tri so " +( i + 1 )+" : ");
            a[i] = sc.nextInt();
        }
        int[] b = new int[n+1];
        for (int i = 0; i < a.length; i++){
            if (i < x) {
                b[i] = a[i];
            }
            else if (i == x) {
                b[i] = k;
                // temp = a[i];
                b[i + 1] =  a[i];
            }
            else{
                b[i + 1] = a[i];
                // temp = a[i];
            }
        }
        for (int i = 0; i < b.length; i ++){
            System.out.print(b[i] + " ");
        }

    }
}