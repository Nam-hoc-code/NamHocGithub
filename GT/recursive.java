// Dùng đệ quy tính số lẻ trong mảng
package GT;
import java.util.Scanner;
public class recursive {
    public static int Sum_le (int[] arr, int n){
        if (n == -1) return 0;
        else{
            if (arr[n] % 2 == 0){
                return Sum_le(arr, n - 1);
            }
            else{
                return arr[n] + Sum_le(arr, n - 1);
            }
        }
    }
    // private String display() {
    //     return "HHHH";
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Nhap so phan tu mang :");
        int n  = sc.nextInt();
        int[] arr = new int[n];
        for ( int i = 0; i < arr.length; i ++ ){
            System.out.print("Nhap gia tri phan tu " + (i+1) +" : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Ket qua : ");
        System.out.println(Sum_le(arr,n-1));
        // System.out.println(display());
        sc.close();
    }
}
    
