package Baitap;
import java.util.Scanner;

class nhap {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        boolean result = true;
        String str1  =  Integer.toString(x);
        String str2 = ""; 
        for (int i = str1.length() - 1 ; i >= 0; i --){
            
            else {
                str2  += str1.charAt(i);
            }
        }
        if (result == true){
        int y = Integer.parseInt(str2);
            if (x == y){
                result = true;
            }
            else {
                result = false;
            }       
        }
        return result;    }
}


class Solution {
    public boolean isPalindrome(int x) {
        String str1  =  Integer.toString(x);
        String str2 = ""; 
        boolean result = true;
        for (int i =  str1.length() -1; i >= 0; i --){
            if (str1.charAt(i) <= '0' && str1.charAt(i) <= '9'){
                result = false; 
                break;
            }
            else {
                str2  += str1.charAt(i);
            }
        }
        if (result == true){
        int y = Integer.parseInt(str2);
            if (x == y){
                result = true;
            }
            else {
                result = false;
            }       
        }
        return result;
    }
}
// public class nhap {
//     public static int maxOfArray(int arr[]) {
//         int max = arr[0];
//         for (int i = 1; i < arr.length; i++){
//             if (max < arr[i]){
//                 max = arr[i];
//             }
//         } 
//         return max;
//     }
//     public static double  maxOfArray(double arr[]) {
//         double max = arr[0];
//         for (int i = 1; i < arr.length; i++){
//             if (max < arr[i]){
//                 max = arr[i];
//             }
//         }
//         return max;
//     }
//     public static int  minOfArray(int arr[]) {
//         int min = arr[0];
//         for (int i = 1; i < arr.length; i++){
//             if (min > arr[i]){
//                 min = arr[i];
//             }
//         } 
//         return min;
//     }
//     public static double minOfArray(double arr[]) {
//         double min = arr[0];
//         for (int i = 1; i < arr.length; i++){
//             if (min < arr[i]){
//                 min = arr[i];
//             }
//         }
//         return min;
//     }

    
// }
//     // public static void main (String[] args) {
//     //     Scanner sc = new Scanner(System.in);
//     //     int n = sc.nextInt();
//     //     int[] a = new int[n];
//     //     for (int i = 0; i < n; i ++){
//     //         a[i] = sc.nextInt();
//     //     }

//     //     int i = 0; 
//     //     int anwer = 1;
//     //     if (a[i] >= a[i+1]){
//     //         for ( int j = i+1; i < n; i ++){
//     //             if (a[i] < a[j]) {
//     //                 anwer = 0;
//     //             }
//     //         }
//     //     }
//     //     else {
//     //         for ( int j = i+1; i < n; i ++){
//     //             if (a[i] > a[j]) {
//     //                 anwer = 0;
//     //             }
//     //         }
//     //     }
//     //     if (anwer == 0) {
//     //         System.out.println("Yes");
//     //     }
//     //     else {
//     //         System.out.println("No");
//     //     }
//     // }

// // public class nhap {
// //     static int x;
// //     public static int abs(int x){
// //         return (x < 0) ? x*-1:x;
// //     }
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         x = sc.nextInt();
// //         System.out.println(abs(x));
// //     }
// // }


// // public class Statement {
// // 	public static void main(String[] args) {
// // 		Scanner sc = new Scanner(System.in);
// // 		int so1 = sc.nextInt();
// //         int so2 = sc.nextInt();
// //         int so3 = sc.nextInt();
// //         if (so1 == so2 && so1 > so3 || so1 > so2 && so1 == so3 || so1 > so2 && so1 > so3) {
// //             System.out.print(so1);
// //         }
// //         else if (so2 == so1 && so2 > so3 || so2 > so1 && so2 == so3 || so2 > so1 && so2 > so3){
// //             System.out.print(so2);
// //         }
// //         else if (so3 == so2 && so3 > so1 || so3 > so2 && so3 == so1 || so3 > so2 && so3 > so1){
// //             System.out.print(so3);
// //         }
// // 		else {
// // 			System.out.println(so1);
// // 		}
// // 	}
// // }
