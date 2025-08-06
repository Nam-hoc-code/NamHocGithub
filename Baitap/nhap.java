	package Baitap;
	import java.util.Scanner;
	public class nhap {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			char c =(char) (sc.next().charAt(0) + 1); 
			// sc.next : nhập dữ liệu; charAt lấy index tron unicode của ký tự đầu tiên (0) d =84 
			// (sc.next().charAt(0) + 1) kết thúc lấy được index trong bảng unicode vd d = 84 + 1 = 85 
			// (char) để  --> ký tự 85 -> e
			System.out.print(c);
		}
	}



