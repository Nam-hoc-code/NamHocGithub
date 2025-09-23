package javaBasic;

import java.util.Scanner;

public class BaitapLT {
	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print(" Enter number a :");
      int a = sc.nextInt();
      System.out.print(" Enter number b :");
      int b = sc.nextInt();
      int tich = 1;
      while ( b > 0 ){
          tich *= a;
          b--;
      }
      System.out.print(tich);
	}
}

// (9/8/25)
// package javaBasic;
// import java.util.Scanner;
// public class nhap {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int gap = 5;
// 		for (int i = 0; i < 5; i++) {
// 			for (int j = 0; j < 5; j++) {
//                 System.out.print(j + gap +" ");
// 			}
//             gap += 5;
// 			System.out.println();
// 		}
//     }

// }

// 9/8/25
// import java.util.Scanner;

// public class nhap {
// 	public static void main(String[] args) {
// 		Scanner sc = new Scanner(System.in);
// 		int n = sc.nextInt();
// 		while(n <= 100) {
// 			if (n % 2 == 0){
//                 System.out.print(n + " ");
//             }
//             n++;
// 		}
// 	}
// }
// import java.util.Arrays;
// import java.util.Scanner;
// public class BaitapLT {
//   public static void main(String[] args) {
//   	Scanner sc = new Scanner(System.in);
//     String[] cars = new String[4];
//     System.out.print("Enter the number elements of array : ");
//     int n = sc.nextInt();
//     System.out.println("Enter car name :");
//     for ( int i = 0; i <= n -1; i++) {    	
//     	String car_name = sc.next();
//         cars[i] = car_name;
//     }
//     System.out.println(Arrays.toString(cars)); // in mảng kiểu Sstring
//   }
// }
//{"Volvo", "BMW", "Ford", "Mazda"};

