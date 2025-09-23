package Baitap;
// Nhập và một số nguyên dương n, tiếp theo là n số nguyên dương
// lần lượt là các phần tử của một dãy số a. 
// Hãy kiểm tra xem dãy a có phải là dãy đơn điệu hay không, trả về "YES" nếu có, "NO" nếu không.
// Một dãy đơn điệu khi nó là dãy số tăng (a[i] > a[i-1]), hoặc dãy số giảm (a[i] < a[i-1]).
import java.util.Scanner;
public class Bai12 {
    public static void main(String[] args) {
        // tạo dữ liệu
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap n: ");
        int n  = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i ++){
            a[i] = sc.nextInt();
        }
        int answer = -1;
        int i;
        // for 1 : tìm xem mảng a đơn điệu theo chiều tăng lên hay giảm xuống
        for ( i = 1; i < n; i++ ){
            if (a[0] == a[i]){
                continue;
            }
            else if (a[0] < a[i]){
                answer = 1;
                break;
            }
            else {
                answer = 0;
                break;
            }
        }
        // for 2 : xác minh việc đơn điệu đó có đúng với toàn bộ mảng còn lại
        for (int j = i+1; j < n-1; j ++){
            if (a[j] > a[j+1] && answer == 1){
                answer = -1;
                break;
            }
            else if (a[j] < a[j+1] && answer == 0){
                answer = -1;
                break;
            }
        }
        // đưa kết quả
        if (answer == -1) {
            System.out.println("No");
        }
        else {
            System.out.println("Yes");
        }

        }

    }

