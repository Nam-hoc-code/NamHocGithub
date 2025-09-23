package GT;
import java.util.Scanner;
// cho hai mảng gộp hai mảng lại với nhau a + b vd: a = 1,2 ; b = 3,4 => c = 1,3,2,4
public class array2 {
    public static void main(String[] args) {
    // tạo dữ liệu.
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n : ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++){
           System.out.print("Nhap gia tri "  + i + " : ");
           a[i] = sc.nextInt();
        }
        
        System.out.print("Nhap m :");
        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++){
            System.out.print("Nhap gia tri "  + i + " : ");
            b[i] = sc.nextInt();
        }        
    // Main code
        int i = 0, j = 0;
        int[] c = new int[m + n];
        int index = 0;
        while (i < n && j < m ){
            if (a[i] < b[j]){
                c[index] = a[i];
                i ++;
                index ++;
            }
            else {
                c[index] = b[j];
                j ++;
                index ++;
            }
        }
        while (i < n){
            c[index] = a[i];
            i ++;
            index ++;
        }
        while (j < m){
            c[index] = b[j];
            j ++;
            index ++;
        }

        
    // In
        for (int v = 0; v < c.length; v ++){
            System.out.print(c[v] + " ");
        }
    }

}
