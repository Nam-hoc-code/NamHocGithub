package GT;

import java.util.Scanner;

public class Delete_in_arr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("n :");
        int n = sc.nextInt();
        System.out.print("k :");
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i ++) {
            System.out.print( i + ": ");
            a[i] = sc.nextInt();
        }
        int[] b = new int[n-1];
        for (int i = 0; i < k; i ++) {
            b[i] = a[i];
        }
        for (int i = k + 1; i < n ; i ++) {
            b[i-1] = a[i];
        }
        for ( int i = 0; i < b.length; i ++){
            System.out.print(b[i] + " ");
        }
    }
}




// import java.util.Scanner;
// public class array {
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int n = nextInt();
//         int[] a = new int[n];
//         for (int i = 0; i < n; i ++){
//             a[i] = sc.nextInt();
//         }
//         for (int i = 0; i < n; i ++){
//             if (a[i] < 1 ){
//                 continue;
//             }
//             for (int j = 1 ; j < a[i]; j ++) {
//                 if 
//             }
//         }
//    }
// }

