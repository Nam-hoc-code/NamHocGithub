package javaBasic;
// Mảng 2 chiều :
// n = 3, m = 4
// 3 4 8 2
// 5 6 4 9
// 2 3 8 1
// ---------------
// arr[0][0] = 3
// arr[0][1] = 4
// arr[0][2] = 8
// arr[0][3] = 2
// arr[1][0] = 5
// arr[1][1] = 6
// arr[1][2] = 4
// arr[1][3] = 9
// arr[2][0] = 2
// arr[2][1] = 3
// arr[2][2] = 8
// arr[2][3] = 1

import java.util.Scanner;
public class Array2chieu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println("Nhap so hang cua mang 2 chieu :");
        int n = sc.nextInt();
        System.out.println("Nhap so cot trong mang 2 chieu :");
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        int i;
        int j;
        for ( i = 0; i < n; i++ ){
            for (j = 0; j < m; j ++){
                System.out.print("Nhap gia tri vi tri " + "n : "+ i +" m :" + j +" :");
                arr[i][j] = sc.nextInt();
            }
        }
        for ( i = 0; i < n; i ++){
            for (j = 0; j < m; j ++){
                System.out.print(arr[i][j] + " ");
            } System.out.println();
        }
    }
}
