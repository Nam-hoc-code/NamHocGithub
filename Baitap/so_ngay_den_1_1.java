// Nhập vào ngày, tháng. 
// Hãy tính và in ra xem ngày nhập vào cách ngày đầu năm bao nhiêu ngày 
// (giả sư năm đó không phải là năm nhuận)
package Baitap;
import java.util.Scanner;
public class so_ngay_den_1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ngay :");
        int ngay = sc.nextInt();
        System.out.print("Nhap thang :");
        int thang = sc.nextInt();
        int tong_ngay = 0;
        for (int i = thang-1; i > 0; i--){
            if (i == 2) {
                tong_ngay += 28;
            }
            else if (i == 4 || i == 6 || i == 9 || i == 11 ) {
                tong_ngay += 30;
            }
            else {
                tong_ngay += 31;
            }
        }
        tong_ngay += ngay;
        System.out.println("Ngày " + ngay + " Tháng " + thang + " cách ngày 1/1 : " + tong_ngay + " ngày");
        sc.close();
    }
}

