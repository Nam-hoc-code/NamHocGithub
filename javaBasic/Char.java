package javaBasic;
import java.util.Scanner;
public class Char {
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     String s = sc.next();
    //     int k = sc.nextInt();
    //     char c = sc.nextchar();
    //     System.out.println(s.charAt(k - 1));
    // } 
    // String.charAt(k-1) thì k - 1
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Nhap chuoi : ");
    //     String s = sc.next();
    //     System.out.println("Nhap ky tu can tim : ");
    //     char c = sc.next().charAt(0);
    //     System.out.println("Vi tri : ");
    //     for ( int i = 0; i < s.length();i ++) {
    //         if (c ==  s.charAt(i)){ 
    //             System.out.println(i + 1 + " ");
    //         }
    //     }
    // }

	// public static void main (String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     String s = sc.next();
    //     char c = sc.next().charAt(0);
    //     int ketqua = -1;
    //     for (int i = 0; i < s.length(); i++){
    //         if ( c == s.charAt(i)){
    //             ketqua = i;
    //             break;
    //         }
    //     } System.out.print(ketqua);
    // }


	// public static void main(String[] args) {
	// 	Scanner sc = new Scanner(System.in);
	// 	String s1 = sc.next();
	// 	String s2 = sc.next();
    //     s1 = s1.toLowerCase();
    //     System.out.println(s1);
    //     System.out.println(s2.toLowerCase());
		// System.out.print(s1.indexOf(s2));

// một số phương thức tương tác kiểu String.
// https://codelearn.io/learning/java-co-ban?activityType=12&activityId=195
    // thay thế các ký tự số.
	// public static void main(String[] args) {
	// 	Scanner sc = new Scanner(System.in);
	// 	String s = sc.next();
	// 	for ( char c = '0'; c <= '9'; c ++){
    //         s = s.replace(c + "", "");
    //         // System.out.println(s.getClass()); display type data
    //     }
    //     System.out.print(s);
    //     sc.close();
	// }

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		int ket_qua = 0;
        for ( int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
                     ket_qua ++;
            }
        }System.out.print(ket_qua);  
        sc.close();       
	}   
}


