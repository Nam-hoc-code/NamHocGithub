package Basic_Java;
// Bài 1: Viết chương trình nhập vào 1 số nguyên từ bàn phím. Hiển thị kết quả số đấy là số
// nguyên tố hay không ?     

// import java.util.Scanner;
// public class Lab3 {
//   public static void main(String[] args) {
//     Scanner scanner = new Scanner(System.in);
//     System.out.println("Nhập vào số muốn kiểm tra :");
//     int a = scanner.nextInt();
//     if (a <= 1) {
//         System.out.println("Không phải số nguyên tố.");
//     }
//     boolean test = true;
//     for (int i = 2; i < Math.sqrt(a); i++) {
//         if (a % i == 0) {
//             test = false;
//         }
//     }

//     if (test == true) {
//         System.out.println(a + " là số nguyên tố.");
//     }
//     else {
//         System.out.println(a + " không là só nguyên tố.");
//     }
//   }
// }


// Bài 2: Viết bảng cửu chương của 1 số nguyên bất kỳ
// import java.util.Scanner;
// public class Lab3 {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Nhập vào số bạn muốn xem bảng cửu chương : ");
//         int a = scanner.nextInt();
//         System.out.printf("Bảng cửu chương ");
//         for (int i = 1; i <= 10 ;i++ ){
//             System.out.printf("%d x %d = %d\n",a,i,a*i);
//         }
//     }
// }

// Bài 3: Viết chương trình nhập vào 1 mảng số nguyên bất kỳ:
// - Sắp xếp và xuất mảng vừa nhập ra màn hình
// - Xuất phần tử có giá trị nhỏ nhất
// - Xuất phần tử có giá trị lớn nhất
import java.util.Arrays;
import java.util.Scanner;
public class Lab3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số phần tử trong mảng Array : ");
        int n = scanner.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++){
            System.out.println("Nhập vào giá trị phần tử thứ "+ i + 1);
            arr[i] = scanner.nextInt();
        
        }
        for (int loop1 = 0; loop1 < arr.length-1; loop1 ++){
            for (int loop2 = loop1 + 1; loop2 < arr.length; loop2 ++){
                if (arr[loop1] > arr[loop2]) {
                    int temp = arr[loop1];
                    arr[loop1] = arr[loop2];
                    arr[loop2] = temp;
                }
            }
        }
        System.out.println("Giá trị lớn nhất :" + arr[arr.length -1]);
        System.out.println("Giá trị nhỏ nhất :" + arr[0]);
        System.out.println(Arrays.toString(arr));
    }
}